package org.project.wallet.domain.response;

import org.project.wallet.database.entity.enums.WalletType;

import java.math.BigDecimal;
import java.util.UUID;

public record WalletResponse(
        UUID id,
        UUID ownerId,
        BigDecimal balance,
        WalletType walletType,
        BigDecimal creditLine,
        Double interestRate,
        Double interestAccrual) {
}