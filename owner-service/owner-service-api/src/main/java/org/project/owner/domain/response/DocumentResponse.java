package org.project.owner.domain.response;


import org.project.owner.database.entity.enums.DocumentType;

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
