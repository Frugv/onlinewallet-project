package org.project.wallet.exception.owner;

import org.project.wallet.exception.ItemNotFoundException;

import java.util.UUID;

public class OwnerNotFoundException extends ItemNotFoundException {
    public OwnerNotFoundException(UUID ownerId) {
        super("Owner with id " + ownerId + " not found");
    }
}