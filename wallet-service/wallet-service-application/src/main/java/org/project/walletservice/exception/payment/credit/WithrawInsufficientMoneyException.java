package org.project.walletservice.exception.payment.credit;

import org.project.walletservice.exception.InsufficientMoneyException;

import java.math.BigDecimal;
import java.util.UUID;

public class WithrawInsufficientMoneyException extends InsufficientMoneyException {
    public WithrawInsufficientMoneyException(UUID walletId, BigDecimal currentBalance) {
        super("The operation cannot be completed successfully for wallet with id " + walletId + ".Please check your balance.Your current balance is:" + currentBalance + ".A withdraw fee of 3% applies.");
    }
}
