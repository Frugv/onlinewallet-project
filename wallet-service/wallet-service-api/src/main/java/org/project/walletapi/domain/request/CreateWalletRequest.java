package org.project.walletapi.domain.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.project.walletapi.database.entity.enums.WalletType;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class CreateWalletRequest {

    @NotNull
    private UUID userId;

    private WalletType walletType;

    private BigDecimal creditLine;
}
