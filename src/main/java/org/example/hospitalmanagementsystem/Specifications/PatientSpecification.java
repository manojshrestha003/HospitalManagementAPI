package org.example.hospitalmanagementsystem.Specifications;

import org.example.hospitalmanagementsystem.entities.Patient;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class PatientSpecification {
    public static Specification<Patient> withFilters(
            String search, String gender, String bloodGroup, String phone
    ){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (search != null && !search.isBlank()) {
                String pattern = "%" + search.toLowerCase() + "%";
                Predicate firstNameMatch = cb.like(cb.lower(root.get("firstName")), pattern);
                Predicate lastNameMatch = cb.like(cb.lower(root.get("lastName")), pattern);
                Predicate addressMatch = cb.like(cb.lower(root.get("address")), pattern);
                predicates.add(cb.or(firstNameMatch, lastNameMatch, addressMatch));
            }
            if (gender != null && !gender.isBlank())
                predicates.add(cb.equal(root.get("gender"), gender));
            if (bloodGroup != null && !bloodGroup.isBlank())
                predicates.add(cb.equal(root.get("bloodGroup"), bloodGroup));
            if (phone != null && !phone.isBlank())
                predicates.add(cb.equal(root.get("phone"), phone));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
