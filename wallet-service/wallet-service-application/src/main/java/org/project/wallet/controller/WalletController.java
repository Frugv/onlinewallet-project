package org.project.wallet.controller;

import lombok.RequiredArgsConstructor;
import org.project.wallet.api.restapi.WalletRestApi;
import org.project.wallet.domain.request.CreateWalletRequest;
import org.project.wallet.service.WalletService;
import org.project.wallet.domain.response.WalletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
public class WalletController implements WalletRestApi {

    private final WalletService walletService;

    @Override
    public WalletResponse createWallet(CreateWalletRequest createWalletRequest) {
        return walletService.createWallet(createWalletRequest);
    }

    @Override
    public WalletResponse findWalletById(UUID id) {
        return walletService.findWalletById(id);
    }

    @Override
    public List<WalletResponse> findAllWallets() {
        return walletService.findAllWallets();
    }

    @Override
    public ResponseEntity<?> deleteWallet(UUID id) {
        walletService.deleteWallet(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public boolean existsByOwnerId(UUID ownerId) {
        return walletService.existsByOwnerId(ownerId);
    }
}
