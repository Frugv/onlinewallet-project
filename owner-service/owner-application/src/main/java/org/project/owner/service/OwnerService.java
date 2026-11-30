package org.project.owner.service;

import org.project.owner.domain.request.CreateFilterOwnerRequest;
import org.project.owner.domain.request.CreateOwnerRequest;
import org.project.owner.domain.request.UpdateOwnerRequest;
import org.project.owner.domain.response.OwnerResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface OwnerService {

    @Transactional
    OwnerResponse createOwner(CreateOwnerRequest createOwnerRequest);

    OwnerResponse findOwnerById(UUID id);

    List<OwnerResponse> findAllOwners();

    @Transactional
    OwnerResponse updateOwner(UUID id, UpdateOwnerRequest updateOwnerRequest);

    @Transactional
    void deleteOwner(UUID id);

    boolean existsByOwnerId(UUID ownerId);

    List<OwnerResponse> findAllOwnersByFilter(CreateFilterOwnerRequest createFilterOwnerRequest);
}
