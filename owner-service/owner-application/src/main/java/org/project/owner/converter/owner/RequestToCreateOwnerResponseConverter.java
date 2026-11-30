package org.project.owner.converter.owner;

import lombok.RequiredArgsConstructor;
import org.project.owner.database.entity.Owner;
import org.project.owner.domain.request.CreateOwnerRequest;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RequestToCreateOwnerResponseConverter {

    public Owner convert(CreateOwnerRequest createOwnerRequest) {
        Owner owner = new Owner();
        owner.setAuthId(createOwnerRequest.getAuthId());
        owner.setFirstName(createOwnerRequest.getFirstName());
        owner.setLastName(createOwnerRequest.getLastName());
        owner.setBirthDate(createOwnerRequest.getBirthDate());
        owner.setEmail(createOwnerRequest.getEmail());
        owner.setPhoneNumber(createOwnerRequest.getPhoneNumber());
        owner.setAddress(createOwnerRequest.getAddress());

        return owner;
    }
}
