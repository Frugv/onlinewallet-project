package org.project.ownerservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.project.ownerapi.domain.request.CreateFilterOwnerRequest;
import org.project.ownerapi.domain.request.CreateOwnerRequest;
import org.project.ownerapi.domain.request.UpdateOwnerRequest;
import org.project.ownerapi.domain.response.OwnerResponse;
import org.project.ownerservice.converter.owner.OwnerToCreateOwnerResponseConverter;
import org.project.ownerservice.converter.owner.RequestToCreateOwnerResponseConverter;
import org.project.ownerservice.converter.owner.RequestToUpdateOwnerResponseConverter;
import org.project.ownerservice.database.entity.Owner;
import org.project.ownerservice.exception.owner.OwnerNotFoundException;
import org.project.ownerservice.exception.owner.OwnerWithWalletsCannotBeDeletedException;
import org.project.ownerservice.repository.OwnerRepository;
import org.project.ownerservice.service.IntegrationWalletService;
import org.project.ownerservice.service.OwnerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;
    private final IntegrationWalletService integrationWalletService;
    private final OwnerToCreateOwnerResponseConverter ownerToCreateOwnerResponseConverter;
    private final RequestToCreateOwnerResponseConverter requestToCreateOwnerResponseConverter;
    private final RequestToUpdateOwnerResponseConverter requestToUpdateOwnerResponseConverter;

    @Override
    public OwnerResponse createOwner(CreateOwnerRequest createOwnerRequest) {

        Owner owner = requestToCreateOwnerResponseConverter.convert(createOwnerRequest);

        ownerRepository.save(owner);

        return ownerToCreateOwnerResponseConverter.convert(owner);
    }

    @Override
    public OwnerResponse findOwnerById(UUID id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException(id));
        return ownerToCreateOwnerResponseConverter.convert(owner);
    }

    @Override
    public List<OwnerResponse> findAllOwners() {
        return ownerRepository.findAll().stream()
                .map(ownerToCreateOwnerResponseConverter::convert)
                .toList();
    }

    @Transactional
    @Override
    public OwnerResponse updateOwner(UUID id, UpdateOwnerRequest updateOwnerRequest) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException(id));

        requestToUpdateOwnerResponseConverter.update(updateOwnerRequest, owner);

        Owner updateOwner = ownerRepository.saveAndFlush(owner);

        return ownerToCreateOwnerResponseConverter.convert(updateOwner);
    }

    @Transactional
    @Override
    public void deleteOwner(UUID id) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException(id));
        checkOwnerHasNoWallet(owner);

        ownerRepository.delete(owner);
    }

    private void checkOwnerHasNoWallet(Owner owner) {
        if (integrationWalletService.existsByOwnerId(owner.getId())) {
            throw new OwnerWithWalletsCannotBeDeletedException(owner.getId());
        }
    }

    @Override
    public boolean existsByOwnerId(UUID ownerId) {
        return ownerRepository.existsOwnerById(ownerId);
    }

    @Override
    public List<OwnerResponse> findAllOwnersByFilter(CreateFilterOwnerRequest createFilterOwnerRequest) {
        return ownerRepository.findAllOwnersByFilter(createFilterOwnerRequest).stream()
                .map(ownerToCreateOwnerResponseConverter::convert)
                .toList();
    }
}
