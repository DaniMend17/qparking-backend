package com.github.danimend17.qparking.parkingaccess.internal.domain;

import com.github.danimend17.qparking.parking.ParkingAccessInfo;
import com.github.danimend17.qparking.shared.enums.CommissionRate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;

@Component
public class ParkingCommissionCalculator {

    public BigDecimal calculate(
            CommissionRate commissionRate,
            BigDecimal commissionValue,
            Duration stayDuration
    ) {
        if (CommissionRate.HOURLY == commissionRate) {
            return commissionValue.multiply(BigDecimal.valueOf(stayDuration.toHours() + 1));
        }
        return commissionValue.multiply(BigDecimal.valueOf(stayDuration.toDays() + 1));
    }

    public BigDecimal getParkingCommission(ParkingAccessInfo parking) {
        return CommissionRate.HOURLY == parking.commissionRate()
                ? parking.hourlyRate()
                : parking.flatRate();
    }

}
