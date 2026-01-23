package org.project.ownerservice.repository;

import org.project.ownerservice.database.entity.Owner;
import org.project.ownerservice.repository.criteria.OwnerRepositoryCriteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, UUID>, OwnerRepositoryCriteria {

    boolean existsOwnerById(UUID ownerId);
}
