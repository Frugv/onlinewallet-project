package org.project.wallet.domain.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AmountRequest {

    @NotNull
    private BigDecimal amount;

    @NotNull
    @Pattern(regexp = "\\d{4,6}")
    private String pin;
}
