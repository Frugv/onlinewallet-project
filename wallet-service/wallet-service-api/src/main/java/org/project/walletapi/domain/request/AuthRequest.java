package org.project.walletapi.domain.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRequest {

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Используй только латинские буквы")
    private String username;

    @NotBlank
    @Size(min = 8)
    private String password;
}
