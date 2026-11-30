package org.project.wallet.domain.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.project.wallet.database.entity.enums.WalletType;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class CreateWalletRequest {

    @NotNull
    private UUID userId;

    @NotNull
    @Pattern(regexp = "\\d{4,6}")
    private String pin;

    private WalletType walletType;

    private BigDecimal creditLine;
}
