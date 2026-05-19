package org.project.walletservice.controller;

import lombok.RequiredArgsConstructor;
import org.project.walletapi.api.restapi.PaymentRestApi;
import org.project.walletapi.domain.request.AmountRequest;
import org.project.walletapi.domain.request.TransferRequest;
import org.project.walletapi.domain.response.TransferResponse;
import org.project.walletapi.domain.response.WalletResponse;
import org.project.walletservice.service.PaymentService;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PaymentController implements PaymentRestApi {

    private final PaymentService paymentService;

    @Override
    public WalletResponse deposit(UUID walletId, AmountRequest amount) {
        return paymentService.deposit(walletId, amount);

    }

    @Override
    public WalletResponse withdraw(UUID walletId, AmountRequest amount) {
        return paymentService.withdraw(walletId, amount);
    }

    @Override
    public TransferResponse transfer(UUID sourceWalletId, TransferRequest transferRequest) {
        return paymentService.transfer(sourceWalletId, transferRequest);
    }
}
