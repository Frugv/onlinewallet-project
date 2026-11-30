package org.project.owner.service;

import java.util.UUID;

public interface IntegrationWalletService {

    boolean existsByOwnerId(UUID ownerId);
}
