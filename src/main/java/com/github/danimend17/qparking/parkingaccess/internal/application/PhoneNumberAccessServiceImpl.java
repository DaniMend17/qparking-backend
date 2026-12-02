package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.accessreader.AccessReaderDto;
import com.github.danimend17.qparking.accessreader.AccessReaderQueryService;
import com.github.danimend17.qparking.parking.ParkingAccessInfo;
import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.parkingaccess.internal.web.ParkingAccessResponse;
import com.github.danimend17.qparking.parkingaccess.internal.web.PhoneNumberAccessRequest;
import com.github.danimend17.qparking.parkingaccess.internal.domain.ActiveEntry;
import com.github.danimend17.qparking.parkingaccess.internal.domain.DuplicateActiveParkingEntryException;
import com.github.danimend17.qparking.parkingaccess.internal.domain.InvalidParkingAccessException;
import com.github.danimend17.qparking.parkingaccess.internal.infrastructure.persistence.ActiveEntryRepository;
import com.github.danimend17.qparking.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
@RequiredArgsConstructor
class PhoneNumberAccessServiceImpl implements PhoneNumberAccessService {

    private final ActiveEntryRepository activeEntryRepository;
    private final UserParkingService userParkingService;
    private final AccessReaderQueryService accessReaderQueryService;
    private final UserService userService;

    @Override
    public ParkingAccessResponse registerParkingAccess(Long readerId, PhoneNumberAccessRequest phoneNumberRequest) {
        final LocalDateTime entryTime = LocalDateTime.now();
        final ParkingAccessInfo parking = userParkingService.getUserParkingAccessInfo(entryTime);

        final AccessReaderDto entryReader = accessReaderQueryService.getParkingReader(readerId, parking.parkingId());
        if (!entryReader.isEntry()) {
            throw new InvalidParkingAccessException("Parking entry is not allowed on an exit reader.");
        }
        if (!parking.isOpen()) {
            throw new InvalidParkingAccessException("Parking entry time is before parking schedule opening time");
        }

        final Long userId = userService.getUserByPhoneNumber(phoneNumberRequest.phoneNumber()).userId();

        if (activeEntryRepository.existsByUserIdAndParkingId(userId, parking.parkingId())) {
            throw new DuplicateActiveParkingEntryException(userId);
        }
        final ActiveEntry savedEntry = activeEntryRepository.save(ActiveEntry.of(
                parking.parkingId(),
                entryReader.readerId(),
                userId,
                entryTime
        ));
        return new ParkingAccessResponse(
                parking.parkingName(),
                entryReader.accessName(),
                savedEntry.getScanTime()
        );
    }
}
