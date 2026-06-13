package org.example.hospitalmanagementsystem.dto;

public record DoctorResponseDTO(

        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        String specialization,
        Integer yearsOfExperience,
        String departmentName

) {}