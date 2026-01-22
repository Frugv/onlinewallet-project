package org.project.ownerservice.converter.owner;

import lombok.RequiredArgsConstructor;
import org.project.ownerservice.database.entity.Owner;
import org.project.ownerapi.domain.response.OwnerResponse;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OwnerToCreateOwnerResponseConverter {

    public OwnerResponse convert(Owner owner) {

        return new OwnerResponse(
                owner.getId(),
                owner.getFirstName(),
                owner.getLastName(),
                owner.getBirthDate(),
                owner.getEmail(),
                owner.getPhoneNumber(),
                owner.getAddress()
        );
    }
}
