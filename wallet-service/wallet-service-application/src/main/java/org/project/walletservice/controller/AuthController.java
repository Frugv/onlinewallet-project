package org.project.walletservice.controller;

import lombok.RequiredArgsConstructor;
import org.project.walletapi.api.restapi.AuthRestApi;
import org.project.walletapi.domain.request.AuthRequest;
import org.project.walletapi.domain.request.LoginRequest;
import org.project.walletapi.domain.response.AuthResponse;
import org.project.walletservice.service.AuthService;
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
