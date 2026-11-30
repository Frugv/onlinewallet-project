package org.project.wallet.service;

import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

public interface InterestAccrualService {

    @Transactional
    void accrueMonthlyInterest();

    BigDecimal accrueWithdrawalRate(BigDecimal amount);

    BigDecimal accrueTransferRate(BigDecimal amount);
}
