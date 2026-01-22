package org.project.walletservice.converter.auth;

import lombok.RequiredArgsConstructor;
import org.project.walletservice.database.entity.Auth;
import org.project.walletapi.domain.response.AuthResponse;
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
