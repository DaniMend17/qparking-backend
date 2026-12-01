package com.github.danimend17.qparking.accesshistory;

import java.time.LocalDateTime;

public record UserParkingAccessHistoryDto(
        Long userId,
        Long parkingTransactionId,
        String entryName,
        String exitName,
        LocalDateTime firstScanTime,
        LocalDateTime lastScanTime,
        Long accessDuration
) {
}
