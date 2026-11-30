package org.project.wallet.exception.owner;

import org.project.wallet.exception.ItemExistsException;

public class OwnerExistsException extends ItemExistsException {
    public OwnerExistsException(String ownerData) {
        super("Owner with such data " + ownerData + " exists");
    }
}
