package org.project.walletservice.exception.wallet;

import org.project.walletservice.exception.ItemCannotBeDeletedException;

import java.util.UUID;

public class WalletWithBalanceCannotBeDeletedException extends ItemCannotBeDeletedException {
    public WalletWithBalanceCannotBeDeletedException(UUID walletId) {
        super("Balance wallet with id " + walletId + " is not null. Can't delete wallet!");
    }
}
