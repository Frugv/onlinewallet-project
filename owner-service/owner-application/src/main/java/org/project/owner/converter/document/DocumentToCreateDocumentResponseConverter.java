package org.project.owner.converter.document;

import org.project.owner.database.entity.Document;
import org.project.owner.domain.response.DocumentResponse;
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
