package com.github.danimend17.qparking.user;

import java.math.BigDecimal;

public class InsufficientUserCreditException extends RuntimeException {
    public InsufficientUserCreditException(BigDecimal commissionValue, BigDecimal userCredit) {
        super("Commission value: " + commissionValue + " is greater than user's credit: " + userCredit);
    }
}
