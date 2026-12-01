package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.accessreader.AccessReaderDto;
import com.github.danimend17.qparking.accessreader.AccessReaderQueryService;
import com.github.danimend17.qparking.parking.ParkingDto;
import com.github.danimend17.qparking.parking.UserParkingService;
import com.github.danimend17.qparking.parkingaccess.internal.ParkingAccessResponse;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessRequest;
import com.github.danimend17.qparking.parkingaccess.internal.PhoneNumberAccessService;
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
public class PhoneNumberAccessServiceImpl implements PhoneNumberAccessService {

    private final ActiveEntryRepository activeEntryRepository;
    private final UserParkingService userParkingService;
    private final AccessReaderQueryService accessReaderQueryService;
    private final UserService userService;
    private final ParkingEntryQueryService parkingEntryQueryService;

    @Override
    public ParkingAccessResponse registerParkingAccess(Long readerId, PhoneNumberAccessRequest phoneNumberRequest) {
        final ParkingDto parking = userParkingService.getUserParking();
        final AccessReaderDto entryReader = accessReaderQueryService.getParkingReader(readerId, parking.parkingId());
        if (!entryReader.isEntry()) {
            throw new InvalidParkingAccessException("Parking entry is not allowed on an exit reader.");
        }
        final Long userId = userService.getUserByPhoneNumber(phoneNumberRequest.phoneNumber()).userId();

        if (parkingEntryQueryService.activeParkingEntryExists(userId, parking.parkingId())) {
            throw new DuplicateActiveParkingEntryException(userId);
        }

        final ActiveEntry savedEntry = activeEntryRepository.save(ActiveEntry.builder()
                .readerId(entryReader.readerId())
                .userId(userId)
                .scanTime(LocalDateTime.now())
                .build()
        );
        return new ParkingAccessResponse(
                parking.parkingName(),
                entryReader.accessName(),
                savedEntry.getScanTime()
        );
    }

    @Override
    public void registerParkingExit(Long readerId, PhoneNumberAccessRequest phoneNumberRequest) {

    }
}
