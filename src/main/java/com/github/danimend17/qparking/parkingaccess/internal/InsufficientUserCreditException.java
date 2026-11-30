package com.github.danimend17.qparking.parkingaccess.internal;

import java.math.BigDecimal;

public class InsufficientUserCreditException extends RuntimeException {
    public InsufficientUserCreditException(BigDecimal userCredit) {
        super("Commission value is greater than user's credit: " + userCredit);
    }
}
