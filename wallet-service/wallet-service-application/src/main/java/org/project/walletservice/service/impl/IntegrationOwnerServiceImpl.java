package org.project.walletservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.ownerapi.api.feignclient.OwnerFeignClient;
import org.project.walletservice.service.IntegrationOwnerService;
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
