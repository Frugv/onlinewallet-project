package org.project.ownerapi.domain.response;


import org.project.ownerapi.database.entity.enums.DocumentType;

import java.time.LocalDate;
import java.util.UUID;

public record DocumentResponse(
        UUID id,
        UUID ownerId,
        DocumentType documentType,
        String series,
        String number,
        String issuedBy,
        LocalDate issuedWhen,
        LocalDate validUntil
) {
}
