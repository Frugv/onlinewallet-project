package org.project.ownerservice.converter.document;

import org.project.ownerapi.domain.request.UpdateDocumentRequest;
import org.project.ownerservice.database.entity.Document;
import org.springframework.stereotype.Component;

@Component
public class RequestToUpdateDocumentResponseConverter {

    public void update(UpdateDocumentRequest updateDocumentRequest, Document document) {
        document.setSeries(updateDocumentRequest.getSeries());
        document.setNumber(updateDocumentRequest.getNumber());
        document.setIssuedBy(updateDocumentRequest.getIssuedBy());
        document.setIssuedWhen(updateDocumentRequest.getIssuedWhen());
        document.setValidUntil(updateDocumentRequest.getValidUntil());
    }
}
