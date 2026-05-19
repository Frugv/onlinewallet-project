package org.project.ownerservice.exception.document;

import org.project.ownerservice.exception.ItemNotFoundException;

import java.util.UUID;

public class DocumentNotFoundException extends ItemNotFoundException {
    public DocumentNotFoundException(UUID documentId) {
        super("Document with id " + documentId + " not found");
    }
}
