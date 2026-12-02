package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryDto;
import com.github.danimend17.qparking.accesshistory.UserParkingAccessHistoryService;
import com.github.danimend17.qparking.accessreader.AccessReaderDto;
import com.github.danimend17.qparking.accessreader.AccessReaderQueryService;
import com.github.danimend17.qparking.parking.ParkingDto;
import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.parkingaccess.internal.ActiveEntryDto;
import com.github.danimend17.qparking.parkingaccess.internal.ParkingCheckoutService;
import com.github.danimend17.qparking.parkingaccess.internal.ParkingCheckoutResponse;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessRequest;
import com.github.danimend17.qparking.parkingaccess.internal.domain.ActiveParkingEntryNotFoundException;
import com.github.danimend17.qparking.parkingaccess.internal.domain.InvalidParkingAccessException;
import com.github.danimend17.qparking.parkingaccess.internal.infrastructure.persistence.ActiveEntryRepository;
import com.github.danimend17.qparking.parkingtransaction.ParkingTransactionDto;
import com.github.danimend17.qparking.parkingtransaction.ParkingTransactionService;
import com.github.danimend17.qparking.parkinguser.ParkingUserService;
import com.github.danimend17.qparking.parkinguser.ParkingUserSummaryDto;
import com.github.danimend17.qparking.shared.enums.CommissionRate;
import com.github.danimend17.qparking.user.UserCreditService;
import com.github.danimend17.qparking.user.UserDto;
import com.github.danimend17.qparking.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ParkingCheckoutServiceImpl implements ParkingCheckoutService {

    private final UserParkingService userParkingService;
    private final UserService userService;
    private final UserCreditService userCreditService;
    private final AccessReaderQueryService accessReaderQueryService;
    private final ActiveEntryRepository activeEntryRepository;
    private final ParkingUserService parkingUserService;
    private final ParkingTransactionService parkingTransactionService;
    private final UserParkingAccessHistoryService userParkingAccessHistoryService;

    @Override
    public ParkingCheckoutResponse checkout(Long readerId, PhoneNumberAccessRequest phoneNumberRequest) {
        final ParkingDto parking = userParkingService.getUserParking();

        final AccessReaderDto exitReader = accessReaderQueryService.getParkingReader(readerId, parking.parkingId());
        if (exitReader.isEntry()) {
            throw new InvalidParkingAccessException("Parking exit is not allowed on an access reader.");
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

        final Optional<ParkingUserSummaryDto> parkingUserSummary = parkingUserService
                .getParkingUserSummary(user.userId(), parking.parkingId());

        final LocalDateTime exitTime = LocalDateTime.now();
        final Duration stayDuration = Duration.between(activeEntry.scanTime(), exitTime);

        final BigDecimal commissionValue = parkingUserSummary
                .map(parkingUser ->
                        calculateTotalCommissionValue(
                                parkingUser.commissionPeriod(),
                                parkingUser.commissionValue(),
                                stayDuration
                        )
                ).orElseGet(() -> calculateTotalCommissionValue(
                        parking.commissionRate(),
                        getParkingCommissionValue(parking),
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

    private BigDecimal calculateTotalCommissionValue(
            CommissionRate commissionRate,
            BigDecimal commissionValue,
            Duration stayDuration
    ) {
        if (CommissionRate.HOURLY == commissionRate) {
            return stayDuration.toMinutesPart() >= 30
                    ? commissionValue.multiply(BigDecimal.valueOf(stayDuration.toHours() + 1))
                    : commissionValue.multiply(BigDecimal.valueOf(stayDuration.toHours()));
        }
        return commissionValue.multiply(BigDecimal.valueOf(stayDuration.toDays() + 1));
    }

    private BigDecimal getParkingCommissionValue(ParkingDto parking) {
        return CommissionRate.HOURLY == parking.commissionRate()
                ? parking.hourlyRate()
                : parking.flatRate();
    }

}
