package org.project.ownerservice.service;

import java.util.UUID;

public interface IntegrationWalletService {

    boolean existsByOwnerId(UUID ownerId);
}
