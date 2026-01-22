package org.project.ownerservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.ownerservice.service.IntegrationWalletService;
import org.project.walletapi.api.feignclient.WalletFeignClient;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IntegrationWalletServiceImpl implements IntegrationWalletService {

    private final WalletFeignClient walletFeignClient;

    @Override
    public boolean existsByOwnerId(UUID ownerId) {
        return walletFeignClient.existsByOwnerId(ownerId);
    }
}
