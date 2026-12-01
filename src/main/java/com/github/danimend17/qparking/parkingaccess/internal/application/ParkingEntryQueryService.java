package com.github.danimend17.qparking.parkingaccess.internal.application;

import com.github.danimend17.qparking.parkingaccess.internal.ActiveEntryDto;

public interface ParkingEntryQueryService {

    ActiveEntryDto getUserActiveEntry(Long userId, Long parkingId);

    boolean activeParkingEntryExists(Long userId, Long parkingId);

}
