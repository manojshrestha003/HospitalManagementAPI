package org.example.hospitalmanagementsystem.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.aspectj.apache.bcel.classfile.Module;
import org.example.hospitalmanagementsystem.Services.DepartmentService;
import org.example.hospitalmanagementsystem.entities.Department;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Department createDepartment(@RequestBody @Valid Department department) {
        return departmentService.createDepartment(department);
    }

    @GetMapping
    public List<Department> getDepartments(
            @RequestParam(required = false) String search
    ) {
        return departmentService.getDepartments(search);
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Long id ){
        return departmentService.getDepartmentById(id);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Department updateDepartment(
            @PathVariable Long id,
            @RequestBody @Valid Department department) {

        return departmentService.updateDepartment(department, id);
    }
}
