package org.project.ownerservice.exception;

public class ItemCannotBeDeletedException extends RuntimeException {
    public ItemCannotBeDeletedException(String message) {
        super(message);
    }
}
