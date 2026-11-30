package org.project.wallet.converter.auth;

import lombok.RequiredArgsConstructor;
import org.project.wallet.database.entity.Auth;
import org.project.wallet.domain.response.AuthResponse;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthToCreateAuthResponseConverter {

    public AuthResponse convert(Auth auth) {

        return new AuthResponse(
                auth.getId(),
                auth.getUsername()
        );
    }
}
