package com.github.danimend17.qparking.parkingaccess.internal;

import java.time.LocalDateTime;

public record ParkingCheckoutSummaryDto(
        String entryName,
        String exitName,
        LocalDateTime firstScanTime,
        LocalDateTime lastScanTime,
        Integer accessDuration
) {
}
