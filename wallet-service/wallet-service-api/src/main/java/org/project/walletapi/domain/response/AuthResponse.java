package org.project.walletapi.domain.response;

import java.util.UUID;

public record AuthResponse(
        UUID id,
        String username
) {
}
