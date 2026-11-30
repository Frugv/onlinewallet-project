package org.project.wallet.domain.response;

import java.util.UUID;

public record AuthResponse(
        UUID id,
        String username
) {
}
