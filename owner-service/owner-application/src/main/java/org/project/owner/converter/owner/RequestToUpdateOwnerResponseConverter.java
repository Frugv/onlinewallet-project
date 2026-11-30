package org.project.owner.converter.owner;

import org.project.owner.domain.request.UpdateOwnerRequest;
import org.project.owner.database.entity.Owner;
import org.springframework.stereotype.Component;

@Component
public class RequestToUpdateOwnerResponseConverter {

    public void update(UpdateOwnerRequest updateOwnerRequest, Owner owner) {
        owner.setFirstName(updateOwnerRequest.getFirstName());
        owner.setLastName(updateOwnerRequest.getLastName());
        owner.setBirthDate(updateOwnerRequest.getBirthDate());
        owner.setEmail(updateOwnerRequest.getEmail());
        owner.setPhoneNumber(updateOwnerRequest.getPhoneNumber());
        owner.setAddress(updateOwnerRequest.getAddress());
    }
}
