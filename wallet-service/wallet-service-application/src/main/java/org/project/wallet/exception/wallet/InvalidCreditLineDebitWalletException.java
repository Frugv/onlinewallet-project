package org.project.wallet.exception.wallet;

public class InvalidCreditLineDebitWalletException extends RuntimeException {
    public InvalidCreditLineDebitWalletException() {
        super("Credit line for debit wallet must be zero");
    }
}
