package org.project.walletservice.exception.owner;

import org.project.walletservice.exception.ItemExistsException;

public class OwnerExistsException extends ItemExistsException {
    public OwnerExistsException(String ownerData) {
        super("Owner with such data " + ownerData + " exists");
    }
}
