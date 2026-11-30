package org.project.owner.converter.owner;

import lombok.RequiredArgsConstructor;
import org.project.owner.database.entity.Owner;
import org.project.owner.domain.response.OwnerResponse;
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
