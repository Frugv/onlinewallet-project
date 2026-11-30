package org.project.wallet.service;

import org.project.wallet.domain.request.AmountRequest;
import org.project.wallet.domain.request.TransferRequest;
import org.project.wallet.domain.response.TransferResponse;
import org.project.wallet.domain.response.WalletResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public interface PaymentService {

    @Transactional
    WalletResponse deposit(UUID walletId, AmountRequest amountRequest);

    @Transactional
    WalletResponse withdraw(UUID walletId, AmountRequest amountRequest);

    @Transactional
    TransferResponse transfer(UUID sourceWalletId, TransferRequest transferRequest);
}