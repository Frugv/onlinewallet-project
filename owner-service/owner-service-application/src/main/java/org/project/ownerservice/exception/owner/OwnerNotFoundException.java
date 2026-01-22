package org.project.ownerservice.exception.owner;

import org.project.ownerservice.exception.ItemNotFoundException;

import java.util.UUID;

public class OwnerNotFoundException extends ItemNotFoundException {
    public OwnerNotFoundException(UUID ownerId) {
        super("Owner with id " + ownerId + " not found");
    }
}