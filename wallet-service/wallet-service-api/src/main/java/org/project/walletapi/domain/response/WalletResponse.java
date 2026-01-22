package org.project.walletapi.domain.response;

import org.project.walletapi.database.entity.enums.WalletType;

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