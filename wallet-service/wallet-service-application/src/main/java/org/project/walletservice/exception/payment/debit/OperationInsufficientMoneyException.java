package org.project.walletservice.exception.payment.debit;

import org.project.walletservice.exception.InsufficientMoneyException;

import java.math.BigDecimal;
import java.util.UUID;

public class OperationInsufficientMoneyException extends InsufficientMoneyException {
    public OperationInsufficientMoneyException(UUID walletId, BigDecimal currentBalance) {
        super("The operation cannot be completed successfully for wallet with id " + walletId + ".Please check your balance.Your current balance is:" + currentBalance);
    }
}
