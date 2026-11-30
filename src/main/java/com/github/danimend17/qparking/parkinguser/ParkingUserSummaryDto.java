package com.github.danimend17.qparking.parkinguser;

import com.github.danimend17.qparking.shared.enums.CommissionRate;

import java.math.BigDecimal;

public record ParkingUserSummaryDto(
        Long parkingUserId,
        String roleName,
        CommissionRate commissionPeriod,
        BigDecimal commissionValue
) {
}
