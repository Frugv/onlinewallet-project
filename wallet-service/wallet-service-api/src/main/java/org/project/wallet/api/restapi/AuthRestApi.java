package org.project.wallet.api.restapi;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.project.wallet.domain.request.AuthRequest;
import org.project.wallet.domain.request.LoginRequest;
import org.project.wallet.domain.response.AuthResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(
        name = "Controller: Auth",
        description = "API методов: Auth && Registration"
)
@RequestMapping("/auth")
public interface AuthRestApi {

    @PostMapping("/register")
    AuthResponse register(@Valid @RequestBody AuthRequest authRequest);

    @PostMapping("/login")
    ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest);
}
