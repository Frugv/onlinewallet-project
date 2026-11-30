package org.project.wallet.service;

import org.project.wallet.domain.request.AuthRequest;
import org.project.wallet.domain.response.AuthResponse;

public interface AuthService {

    AuthResponse register(AuthRequest authRequest);
}
