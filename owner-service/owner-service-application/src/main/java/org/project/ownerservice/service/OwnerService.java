package org.project.ownerservice.service;

import org.project.ownerapi.domain.request.CreateFilterOwnerRequest;
import org.project.ownerapi.domain.request.CreateOwnerRequest;
import org.project.ownerapi.domain.request.UpdateOwnerRequest;
import org.project.ownerapi.domain.response.OwnerResponse;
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
