package org.example.hospitalmanagementsystem.Services;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Repositories.DepartmentRepository;
import org.example.hospitalmanagementsystem.Specifications.DepartmentSpecification;
import org.example.hospitalmanagementsystem.entities.Department;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public Department createDepartment(Department department){
       return  departmentRepository.save(department);
    }

    public List<Department> getDepartments(String search)
    {
        Specification<Department> spec = DepartmentSpecification.withFilters(search);
        return departmentRepository.findAll(spec);
    }

    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    public Department updateDepartment(Department department, Long id ){
        Department depart = departmentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("No deaprtment found with  this id "+id));

        depart.setName(department.getName());
        depart.setDescription(department.getDescription());

        return departmentRepository.save(depart);
    }



}
