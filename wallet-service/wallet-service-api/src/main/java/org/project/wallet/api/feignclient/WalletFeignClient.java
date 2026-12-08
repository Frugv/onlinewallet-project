package org.project.wallet.api.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "wallet-service", url = "${integration.wallet.url:http://localhost:8083}")
public interface WalletFeignClient {

    @GetMapping("/wallets/internal/wallets/exists-owner/{ownerId}")
    boolean existsByOwnerId(@PathVariable("ownerId") UUID ownerId);
}
