package org.project.walletservice.service;

import org.project.walletapi.domain.request.AuthRequest;
import org.project.walletapi.domain.response.AuthResponse;

public interface AuthService {

    AuthResponse register(AuthRequest authRequest);
}
