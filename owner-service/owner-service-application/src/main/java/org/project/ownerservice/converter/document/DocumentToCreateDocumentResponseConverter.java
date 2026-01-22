package org.project.ownerservice.converter.document;

import org.project.ownerservice.database.entity.Document;
import org.project.ownerapi.domain.response.DocumentResponse;
import org.springframework.stereotype.Service;

@Service
public class DocumentToCreateDocumentResponseConverter {

    public DocumentResponse convert(Document document) {

        return new DocumentResponse(
                document.getId(),
                document.getOwnerId(),
                document.getDocumentType(),
                document.getSeries(),
                document.getNumber(),
                document.getIssuedBy(),
                document.getIssuedWhen(),
                document.getValidUntil()
        );
    }
}
