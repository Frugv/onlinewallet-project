package org.project.walletservice.exception.payment.credit;

import org.project.walletservice.exception.InsufficientMoneyException;

import java.util.UUID;

public class MinimumTransferMoneyException extends InsufficientMoneyException {
    public MinimumTransferMoneyException(UUID walletId) {
        super("The operation cannot be completed successfully for wallet with id " + walletId + ".Minimum transfer amount is 400.");
    }
}
