package org.project.ownerapi.domain.response;

import java.time.LocalDate;
import java.util.UUID;

public record OwnerResponse(
        UUID id,
        String firstname,
        String lastname,
        LocalDate birthDate,
        String email,
        String phone,
        String address
) {
}