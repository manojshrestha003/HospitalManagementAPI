package org.example.hospitalmanagementsystem.Repositories;

import org.example.hospitalmanagementsystem.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
