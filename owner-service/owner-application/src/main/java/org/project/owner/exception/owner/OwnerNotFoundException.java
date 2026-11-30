package org.project.owner.exception.owner;

import org.project.owner.exception.ItemNotFoundException;

import java.util.UUID;

public class OwnerNotFoundException extends ItemNotFoundException {
    public OwnerNotFoundException(UUID ownerId) {
        super("Owner with id " + ownerId + " not found");
    }
}