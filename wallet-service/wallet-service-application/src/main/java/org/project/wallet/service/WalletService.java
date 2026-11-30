package org.project.wallet.service;

import org.project.wallet.domain.request.CreateWalletRequest;
import org.project.wallet.domain.response.WalletResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface WalletService {

    @Transactional
    WalletResponse createWallet(CreateWalletRequest createWalletRequest);

    WalletResponse findWalletById(UUID id);

    List<WalletResponse> findAllWallets();

    @Transactional
    void deleteWallet(UUID id);

    boolean existsByOwnerId(UUID ownerId);
}
