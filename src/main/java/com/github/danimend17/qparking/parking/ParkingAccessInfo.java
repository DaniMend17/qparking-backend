package com.github.danimend17.qparking.parking;

import com.github.danimend17.qparking.shared.enums.CommissionRate;

import java.math.BigDecimal;

public record ParkingAccessInfo(
        Long parkingId,
        String parkingName,
        boolean isOpen,
        CommissionRate commissionRate,
        BigDecimal hourlyRate,
        BigDecimal flatRate
) {
}
