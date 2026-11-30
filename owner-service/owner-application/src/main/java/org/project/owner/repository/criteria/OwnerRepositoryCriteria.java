package org.project.owner.repository.criteria;

import org.project.owner.domain.request.CreateFilterOwnerRequest;
import org.project.owner.database.entity.Owner;

import java.util.List;

public interface OwnerRepositoryCriteria {

    List<Owner> findAllOwnersByFilter(CreateFilterOwnerRequest createFilterOwnerRequest);
}
