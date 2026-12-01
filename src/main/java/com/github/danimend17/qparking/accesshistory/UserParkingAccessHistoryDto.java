package com.github.danimend17.qparking.accesshistory;

import java.time.LocalDateTime;

public record UserParkingAccessHistoryDto(
        String entryName,
        String exitName,
        LocalDateTime firstScanTime,
        LocalDateTime lastScanTime,
        Long accessDuration
) {
}
