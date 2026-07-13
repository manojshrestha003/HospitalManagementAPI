package org.example.hospitalmanagementsystem.Specifications;

import org.example.hospitalmanagementsystem.entities.Patient;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class PatientSpecification {
    public static Specification<Patient> withFilters(
            String firstName, String lastName, String gender,
            String bloodGroup, String address, String phone
    ){
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (firstName != null && !firstName.isBlank())
                predicates.add(cb.equal(root.get("firstName"), firstName));
            if (lastName != null && !lastName.isBlank())
                predicates.add(cb.equal(root.get("lastName"), lastName));
            if (gender != null && !gender.isBlank())
                predicates.add(cb.equal(root.get("gender"), gender));
            if (bloodGroup != null && !bloodGroup.isBlank())
                predicates.add(cb.equal(root.get("bloodGroup"), bloodGroup));
            if (address != null && !address.isBlank())
                predicates.add(cb.equal(root.get("address"), address));
            if (phone != null && !phone.isBlank())
                predicates.add(cb.equal(root.get("phone"), phone));

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
