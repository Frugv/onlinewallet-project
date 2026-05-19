package org.project.ownerservice.repository;

import org.project.ownerservice.database.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, UUID> {

    boolean existsOwnerById(UUID ownerId);
}
