package org.project.wallet.controller;

import lombok.RequiredArgsConstructor;
import org.project.wallet.api.restapi.PaymentRestApi;
import org.project.wallet.domain.request.AmountRequest;
import org.project.wallet.domain.request.TransferRequest;
import org.project.wallet.domain.response.TransferResponse;
import org.project.wallet.domain.response.WalletResponse;
import org.project.wallet.service.PaymentService;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PaymentController implements PaymentRestApi {

    private final PaymentService paymentService;

    @Override
    public WalletResponse deposit(UUID walletId, AmountRequest amountRequest) {
        return paymentService.deposit(walletId, amountRequest);

    }

    @Override
    public WalletResponse withdraw(UUID walletId, AmountRequest amountRequest) {
        return paymentService.withdraw(walletId, amountRequest);
    }

    @Override
    public TransferResponse transfer(UUID sourceWalletId, TransferRequest transferRequest) {
        return paymentService.transfer(sourceWalletId, transferRequest);
    }
}
