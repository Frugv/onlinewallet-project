package org.project.wallet.converter.auth;

import lombok.RequiredArgsConstructor;
import org.project.wallet.database.entity.Auth;
import org.project.wallet.domain.request.AuthRequest;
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
