package com.github.danimend17.qparking.parkingaccess.internal;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ParkingCheckoutSummaryDto(
        LocalDateTime firstScanTime,
        LocalDateTime lastScanTime,
        Long accessDuration,
        BigDecimal commissionValue
) {
}
