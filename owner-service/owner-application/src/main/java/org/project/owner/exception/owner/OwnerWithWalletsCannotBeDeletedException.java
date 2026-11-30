package org.project.owner.exception.owner;

import org.project.owner.exception.ItemCannotBeDeletedException;

import java.util.UUID;

public class OwnerWithWalletsCannotBeDeletedException extends ItemCannotBeDeletedException {
    public OwnerWithWalletsCannotBeDeletedException(UUID ownerId) {
        super("Owner with id " + ownerId + " has wallet. Can't delete owner!");
    }
}
