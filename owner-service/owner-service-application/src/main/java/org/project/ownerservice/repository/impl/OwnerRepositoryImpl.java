package org.project.ownerservice.repository.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.project.ownerapi.domain.request.CreateFilterOwnerRequest;
import org.project.ownerservice.database.entity.Owner;
import org.project.ownerservice.repository.criteria.OwnerRepositoryCriteria;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class OwnerRepositoryImpl implements OwnerRepositoryCriteria {

    @PersistenceContext
    private EntityManager entityManager;


    public List<Owner> findAllOwnersByFilter(CreateFilterOwnerRequest createFilterOwnerRequest) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Owner> criteriaQuery = criteriaBuilder.createQuery(Owner.class);
        Root<Owner> owner = criteriaQuery.from(Owner.class);

        List<Predicate> predicates = new ArrayList<>();

        searchOwnerByFirstName(createFilterOwnerRequest.getFirstName(), predicates, criteriaBuilder, owner);
        searchOwnerByLastname(createFilterOwnerRequest.getLastName(), predicates, criteriaBuilder, owner);
        searchOwnerByBirthDate(createFilterOwnerRequest.getBirthDate(), predicates, criteriaBuilder, owner);
        searchOwnerByEmail(createFilterOwnerRequest.getEmail(), predicates, criteriaBuilder, owner);
        searchOwnerByPhoneNumber(createFilterOwnerRequest.getPhoneNumber(), predicates, criteriaBuilder, owner);
        searchOwnerByAddress(createFilterOwnerRequest.getAddress(), predicates, criteriaBuilder, owner);

        criteriaQuery.select(owner).where(predicates.toArray(new Predicate[0]));
        return entityManager.createQuery(criteriaQuery).getResultList();
    }

    private static void searchOwnerByAddress(String address, List<Predicate> predicates, CriteriaBuilder criteriaBuilder, Root<Owner> owner) {
        if (address != null && !address.isBlank()) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(owner.get("address")), "%" + address.toLowerCase() + "%"));
        }
    }

    private static void searchOwnerByPhoneNumber(String phoneNumber, List<Predicate> predicates, CriteriaBuilder criteriaBuilder, Root<Owner> owner) {
        if (phoneNumber != null && !phoneNumber.isBlank()) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(owner.get("phoneNumber")), "%" + phoneNumber.toLowerCase() + "%"));
        }
    }

    private static void searchOwnerByEmail(String email, List<Predicate> predicates, CriteriaBuilder criteriaBuilder, Root<Owner> owner) {
        if (email != null && !email.isBlank()) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(owner.get("email")), "%" + email.toLowerCase() + "%"));
        }
    }

    private static void searchOwnerByBirthDate(LocalDate birthDate, List<Predicate> predicates, CriteriaBuilder criteriaBuilder, Root<Owner> owner) {
        if (birthDate != null) {
            predicates.add(criteriaBuilder.equal(owner.get("birthDate"), birthDate));
        }
    }

    private static void searchOwnerByLastname(String lastName, List<Predicate> predicates, CriteriaBuilder criteriaBuilder, Root<Owner> owner) {
        if (lastName != null && !lastName.isBlank()) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(owner.get("lastName")), "%" + lastName.toLowerCase() + "%"));
        }
    }

    private static void searchOwnerByFirstName(String firstName, List<Predicate> predicates, CriteriaBuilder criteriaBuilder, Root<Owner> owner) {
        if (firstName != null && !firstName.isBlank()) {
            predicates.add(criteriaBuilder.like(criteriaBuilder.lower(owner.get("firstName")), "%" + firstName.toLowerCase() + "%"));
        }
    }
}
