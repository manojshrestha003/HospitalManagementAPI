package org.example.hospitalmanagementsystem.controllers;

import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Services.PatientService;
import org.example.hospitalmanagementsystem.dto.ApiResponse;
import org.example.hospitalmanagementsystem.entities.Patient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<Patient>> createPatient(@RequestBody Patient patient) {

        Patient savedPatient = patientService.createPatient(patient);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Patient created successfully", savedPatient)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Patient>>> getAllPatients(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) String bloodGroup,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String phone) {

        List<Patient> patients = patientService.getAllPatients(
                firstName, lastName, gender, bloodGroup, address, phone);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Patients fetched successfully", patients)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Patient>> getPatientById(@PathVariable Long id) {

        Patient patient = patientService.getPatientById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Patient found", patient)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Patient>> updatePatient(
            @PathVariable Long id,
            @RequestBody Patient patient) {

        Patient updatedPatient = patientService.updatePatient(patient, id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Patient updated successfully", updatedPatient)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        return ResponseEntity.ok(
                new ApiResponse<>(true, "Patient deleted successfully", null)
        );
    }
}
