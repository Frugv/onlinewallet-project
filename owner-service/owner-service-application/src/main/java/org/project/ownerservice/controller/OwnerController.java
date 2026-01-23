package org.project.ownerservice.controller;

import lombok.RequiredArgsConstructor;
import org.project.ownerapi.api.restapi.OwnerRestApi;
import org.project.ownerapi.domain.request.CreateFilterOwnerRequest;
import org.project.ownerapi.domain.request.CreateOwnerRequest;
import org.project.ownerapi.domain.request.UpdateOwnerRequest;
import org.project.ownerapi.domain.response.OwnerResponse;
import org.project.ownerservice.service.OwnerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class OwnerController implements OwnerRestApi {

    private final OwnerService ownerService;

    @Override
    public OwnerResponse createOwner(CreateOwnerRequest createOwnerRequest) {
        return ownerService.createOwner(createOwnerRequest);
    }

    @Override
    public OwnerResponse findOwnerById(UUID id) {

        return ownerService.findOwnerById(id);
    }

    @Override
    public List<OwnerResponse> findAllOwners() {
        return ownerService.findAllOwners();
    }

    @Override
    public OwnerResponse updateOwner(UUID id, UpdateOwnerRequest updateOwnerRequest) {
        return ownerService.updateOwner(id, updateOwnerRequest);
    }

    @Override
    public ResponseEntity<?> deleteOwner(UUID id) {
        ownerService.deleteOwner(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public boolean existsByOwnerId(UUID ownerId) {
        return ownerService.existsByOwnerId(ownerId);
    }

    @Override
    public List<OwnerResponse> findAllOwnersByFilter(CreateFilterOwnerRequest createFilterOwnerRequest) {
        return ownerService.findAllOwnersByFilter(createFilterOwnerRequest);
    }
}