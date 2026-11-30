package org.project.wallet.exception.wallet;

import org.project.wallet.exception.ItemNotFoundException;

import java.util.UUID;

public class WalletNotFoundException extends ItemNotFoundException {
    public WalletNotFoundException(UUID walletId) {
        super("Wallet with id " + walletId + " not found");
    }
}