package org.project.ownerservice.repository.criteria;

import org.project.ownerapi.domain.request.CreateFilterOwnerRequest;
import org.project.ownerservice.database.entity.Owner;

import java.util.List;

public interface OwnerRepositoryCriteria {

    List<Owner> findAllOwnersByFilter(CreateFilterOwnerRequest createFilterOwnerRequest);
}
