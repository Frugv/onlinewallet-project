package org.project.walletservice.exception.owner;

import org.project.walletservice.exception.ItemNotFoundException;

import java.util.UUID;

public class OwnerNotFoundException extends ItemNotFoundException {
    public OwnerNotFoundException(UUID ownerId) {
        super("Owner with id " + ownerId + " not found");
    }
}