package org.project.walletapi.domain.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class TransferRequest {

    @NotBlank
    private UUID targetWalletId;

    private BigDecimal transferMoney;
}
