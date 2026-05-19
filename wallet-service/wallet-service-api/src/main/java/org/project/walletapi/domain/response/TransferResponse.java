package org.project.walletapi.domain.response;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferResponse(
        UUID sourceWalletId,
        UUID targetWalletId,
        BigDecimal transferMoney,
        BigDecimal balance
) {
}
