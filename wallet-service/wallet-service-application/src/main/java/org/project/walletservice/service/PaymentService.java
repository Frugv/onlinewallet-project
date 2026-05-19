package org.project.walletservice.service;

import org.project.walletapi.domain.request.AmountRequest;
import org.project.walletapi.domain.request.TransferRequest;
import org.project.walletapi.domain.response.TransferResponse;
import org.project.walletapi.domain.response.WalletResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public interface PaymentService {

    @Transactional
    WalletResponse deposit(UUID walletId, AmountRequest amount);

    @Transactional
    WalletResponse withdraw(UUID walletId, AmountRequest amount);

    @Transactional
    TransferResponse transfer(UUID sourceWalletId, TransferRequest transferRequest);
}