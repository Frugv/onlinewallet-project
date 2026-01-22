package org.project.walletservice.converter.auth;

import lombok.RequiredArgsConstructor;
import org.project.walletservice.database.entity.Auth;
import org.project.walletapi.domain.request.AuthRequest;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RequestToCreateAuthResponseConverter {

    public Auth convert(AuthRequest authRequest) {
        Auth auth = new Auth();
        auth.setUsername(authRequest.getUsername());
        auth.setPassword(authRequest.getPassword());

        return auth;
    }
}
