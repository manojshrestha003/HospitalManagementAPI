package org.example.hospitalmanagementsystem.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Services.DoctorService;
import org.example.hospitalmanagementsystem.dto.DoctorRequestDTO;
import org.example.hospitalmanagementsystem.dto.DoctorResponseDTO;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctor")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public DoctorResponseDTO createDoctor(@RequestBody @Valid DoctorRequestDTO requestDTO){
        return doctorService.createDoctor(requestDTO);
    }

    @GetMapping
    public List<DoctorResponseDTO> getAllDoctors(){
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public DoctorResponseDTO getDoctorById(@PathVariable Long id){
        return doctorService.getDoctorById(id);
    }

    @GetMapping("/department/{departmentId}")
    public List<DoctorResponseDTO> getDoctorsByDepartment(@PathVariable Long departmentId) {
        return doctorService.getDoctorByDepartment(departmentId);
    }
}
