package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryDto;
import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryService;
import com.github.danimend17.qparking.accessreader.AccessReaderDto;
import com.github.danimend17.qparking.accessreader.AccessReaderQueryService;
import com.github.danimend17.qparking.parking.ParkingAccessInfo;
import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.parkingaccess.internal.web.ParkingCheckoutResponse;
import com.github.danimend17.qparking.parkingaccess.internal.web.PhoneNumberAccessRequest;
import com.github.danimend17.qparking.parkingaccess.internal.domain.ActiveParkingEntryNotFoundException;
import com.github.danimend17.qparking.parkingaccess.internal.domain.InvalidParkingAccessException;
import com.github.danimend17.qparking.parkingaccess.internal.domain.ParkingCommissionCalculator;
import com.github.danimend17.qparking.parkingaccess.internal.infrastructure.persistence.ActiveEntryRepository;
import com.github.danimend17.qparking.parkingtransaction.ParkingTransactionDto;
import com.github.danimend17.qparking.parkingtransaction.ParkingTransactionService;
import com.github.danimend17.qparking.parkinguser.ParkingUserService;
import com.github.danimend17.qparking.user.UserCreditService;
import com.github.danimend17.qparking.user.UserDto;
import com.github.danimend17.qparking.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
class ParkingCheckoutServiceImpl implements ParkingCheckoutService {

    private final UserParkingService userParkingService;
    private final AccessReaderQueryService accessReaderQueryService;
    private final UserService userService;
    private final ActiveEntryRepository activeEntryRepository;
    private final ParkingUserService parkingUserService;
    private final UserCreditService userCreditService;
    private final ParkingTransactionService parkingTransactionService;
    private final UserParkingAccessHistoryService userParkingAccessHistoryService;
    private final ParkingCommissionCalculator parkingCommissionCalculator;

    @Override
    public ParkingCheckoutResponse checkout(Long readerId, PhoneNumberAccessRequest phoneNumberRequest) {
        final LocalDateTime exitTime = LocalDateTime.now();
        final ParkingAccessInfo parking = userParkingService.getUserParkingAccessInfo(exitTime);

        final AccessReaderDto exitReader = accessReaderQueryService.getParkingReader(readerId, parking.parkingId());
        if (exitReader.isEntry()) {
            throw new InvalidParkingAccessException("Parking exit is not allowed on an access reader.");
        }
        if (!parking.isOpen()) {
            throw new InvalidParkingAccessException("Parking exit time is after parking schedule closing time");
        }
        final UserDto user = userService.getUserByPhoneNumber(phoneNumberRequest.phoneNumber());

        final ActiveEntryDto activeEntry = activeEntryRepository
                .findByUserIdAndParkingId(user.userId(), parking.parkingId())
                .map(parkingEntry -> new ActiveEntryDto(
                        parkingEntry.getActiveEntryId(),
                        accessReaderQueryService.getParkingReaderName(parkingEntry.getReaderId()),
                        parkingEntry.getScanTime()
                ))
                .orElseThrow(() -> new ActiveParkingEntryNotFoundException(user.userId(), parking.parkingId()));

        final Duration stayDuration = Duration.between(activeEntry.scanTime(), exitTime);

        final BigDecimal commissionValue = parkingUserService
                .getParkingUserSummary(user.userId(), parking.parkingId())
                .map(parkingUser -> parkingCommissionCalculator.calculate(
                        parkingUser.commissionPeriod(),
                        parkingUser.commissionValue(),
                        stayDuration
                ))
                .orElseGet(() -> parkingCommissionCalculator.calculate(
                        parking.commissionRate(),
                        parkingCommissionCalculator.getParkingCommission(parking),
                        stayDuration
                ));

        userCreditService.deductCredit(user.userId(), commissionValue);

        final Long parkingTransactionId = parkingTransactionService.addParkingTransaction(new ParkingTransactionDto(
                parking.parkingId(),
                user.userId(),
                commissionValue
        ));

        final UserParkingAccessHistoryDto userParkingAccessHistoryDto = new UserParkingAccessHistoryDto(
                user.userId(),
                parkingTransactionId,
                activeEntry.readerName(),
                exitReader.accessName(),
                activeEntry.scanTime(),
                exitTime,
                stayDuration.getSeconds()
        );
        userParkingAccessHistoryService.registerUserParkingAccessHistory(userParkingAccessHistoryDto);

        final ParkingCheckoutResponse parkingCheckoutResponse = new ParkingCheckoutResponse(
                activeEntry.scanTime(),
                exitTime,
                stayDuration.getSeconds(),
                commissionValue
        );
        activeEntryRepository.deleteById(activeEntry.activeEntryId());

        return parkingCheckoutResponse;
    }

}
