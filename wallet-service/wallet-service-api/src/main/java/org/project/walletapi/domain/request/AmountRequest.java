package org.project.walletapi.domain.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class AmountRequest {

    @NotNull
    private BigDecimal amount;
}
