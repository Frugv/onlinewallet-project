package org.project.wallet.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.owner.api.feignclient.OwnerFeignClient;
import org.project.wallet.service.IntegrationOwnerService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IntegrationOwnerServiceImpl implements IntegrationOwnerService {

    private final OwnerFeignClient ownerFeignClient;

    @Override
    public boolean isOwnerExists(UUID ownerId) {
        return ownerFeignClient.existsByOwnerId(ownerId);
    }
}
