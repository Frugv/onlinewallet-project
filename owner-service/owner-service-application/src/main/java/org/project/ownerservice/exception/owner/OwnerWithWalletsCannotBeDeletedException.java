package org.project.ownerservice.exception.owner;

import org.project.ownerservice.exception.ItemCannotBeDeletedException;

import java.util.UUID;

public class OwnerWithWalletsCannotBeDeletedException extends ItemCannotBeDeletedException {
    public OwnerWithWalletsCannotBeDeletedException(UUID ownerId) {
        super("Owner with id " + ownerId + " has wallet. Can't delete owner!");
    }
}
