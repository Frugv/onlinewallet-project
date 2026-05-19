package org.project.walletservice.exception.wallet;

import org.project.walletservice.exception.ItemNotFoundException;

import java.util.UUID;

public class WalletNotFoundException extends ItemNotFoundException {
    public WalletNotFoundException(UUID walletId) {
        super("Wallet with id " + walletId + " not found");
    }
}