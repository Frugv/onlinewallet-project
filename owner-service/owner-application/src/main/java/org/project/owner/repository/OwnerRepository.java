package org.project.owner.repository;

import org.project.owner.database.entity.Owner;
import org.project.owner.repository.criteria.OwnerRepositoryCriteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, UUID>, OwnerRepositoryCriteria {

    boolean existsOwnerById(UUID ownerId);
}
