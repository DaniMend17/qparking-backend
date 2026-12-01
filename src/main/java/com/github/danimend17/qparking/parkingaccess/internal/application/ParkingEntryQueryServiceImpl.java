package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.accessreader.AccessReaderQueryService;
import com.github.danimend17.qparking.parkingaccess.internal.ActiveEntryDto;
import com.github.danimend17.qparking.parkingaccess.internal.domain.ActiveParkingEntryNotFoundException;
import com.github.danimend17.qparking.parkingaccess.internal.infrastructure.persistence.ActiveEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ParkingEntryQueryServiceImpl implements ParkingEntryQueryService {

    private final ActiveEntryRepository activeEntryRepository;
    private final AccessReaderQueryService accessReaderQueryService;

    @Override
    public ActiveEntryDto getUserActiveEntry(Long userId, Long parkingId) {
        return activeEntryRepository.findByUserId(userId)
                .filter(activeEntry -> accessReaderQueryService
                        .parkingReaderExistsInParking(activeEntry.getReaderId(), parkingId)
                )
                .map(activeEntry -> new ActiveEntryDto(
                        activeEntry.getActiveEntryId(),
                        accessReaderQueryService.getParkingReaderName(activeEntry.getReaderId()),
                        activeEntry.getScanTime()
                ))
                .orElseThrow(() -> new ActiveParkingEntryNotFoundException(userId, parkingId));
    }

    @Override
    public boolean activeParkingEntryExists(Long userId, Long parkingId) {
        return activeEntryRepository.findByUserId(userId)
                .filter(activeEntry -> accessReaderQueryService
                        .parkingReaderExistsInParking(activeEntry.getReaderId(), parkingId)
                ).isPresent();
    }
}
