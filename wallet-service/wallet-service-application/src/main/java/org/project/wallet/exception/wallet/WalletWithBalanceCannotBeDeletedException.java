package org.project.wallet.exception.wallet;

import org.project.wallet.exception.ItemCannotBeDeletedException;

import java.util.UUID;

public class WalletWithBalanceCannotBeDeletedException extends ItemCannotBeDeletedException {
    public WalletWithBalanceCannotBeDeletedException(UUID walletId) {
        super("Balance wallet with id " + walletId + " is not null. Can't delete wallet!");
    }
}
