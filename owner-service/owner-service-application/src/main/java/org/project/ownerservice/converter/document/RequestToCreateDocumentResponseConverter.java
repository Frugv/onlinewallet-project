package org.project.ownerservice.converter.document;

import org.project.ownerservice.database.entity.Document;
import org.project.ownerapi.domain.request.CreateDocumentRequest;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RequestToCreateDocumentResponseConverter {

    public Document convert(CreateDocumentRequest createDocumentRequest, UUID ownerId) {
        Document document = new Document();
        document.setOwnerId(ownerId);
        document.setDocumentType(createDocumentRequest.getDocumentType());
        document.setSeries(createDocumentRequest.getSeries());
        document.setNumber(createDocumentRequest.getNumber());
        document.setIssuedBy(createDocumentRequest.getIssuedBy());
        document.setIssuedWhen(createDocumentRequest.getIssuedWhen());
        document.setValidUntil(createDocumentRequest.getValidUntil());

        return document;
    }
}
