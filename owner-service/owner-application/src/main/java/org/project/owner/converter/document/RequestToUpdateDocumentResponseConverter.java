package org.project.owner.converter.document;

import org.project.owner.domain.request.UpdateDocumentRequest;
import org.project.owner.database.entity.Document;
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
