package com.github.danimend17.qparking.parkingtransaction;

import java.math.BigDecimal;

public record ParkingTransactionDto(
        Long parkingId,
        Long userId,
        BigDecimal transactionValue
) {
}
