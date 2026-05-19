package org.project.walletservice.controller;

import lombok.RequiredArgsConstructor;
import org.project.walletapi.api.restapi.WalletRestApi;
import org.project.walletapi.domain.request.CreateWalletRequest;
import org.project.walletservice.service.WalletService;
import org.project.walletapi.domain.response.WalletResponse;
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
