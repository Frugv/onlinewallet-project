package org.project.wallet.controller;

import lombok.RequiredArgsConstructor;
import org.project.wallet.api.restapi.AuthRestApi;
import org.project.wallet.domain.request.AuthRequest;
import org.project.wallet.domain.request.LoginRequest;
import org.project.wallet.domain.response.AuthResponse;
import org.project.wallet.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController implements AuthRestApi {

    private final AuthService authService;

    @Override
    public AuthResponse register(AuthRequest authRequest) {

        return authService.register(authRequest);
    }

    @Override
    public ResponseEntity<?> login(LoginRequest loginRequest) {
        return null;
    }
}
