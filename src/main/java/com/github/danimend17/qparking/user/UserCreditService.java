package com.github.danimend17.qparking.user;

import java.math.BigDecimal;

public interface UserCreditService {
    void deductCredit(Long userId, BigDecimal credit);

}
