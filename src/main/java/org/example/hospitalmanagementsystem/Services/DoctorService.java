package org.example.hospitalmanagementsystem.Services;

import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Repositories.DepartmentRepository;
import org.example.hospitalmanagementsystem.Repositories.DoctorRepository;
import org.example.hospitalmanagementsystem.dto.DoctorRequestDTO;
import org.example.hospitalmanagementsystem.dto.DoctorResponseDTO;
import org.example.hospitalmanagementsystem.entities.Department;
import org.example.hospitalmanagementsystem.entities.Doctor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    // CREATE DOCTOR
    public DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO) {

        Department department = departmentRepository.findById(requestDTO.departmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Doctor doctor = new Doctor();
        doctor.setFirstName(requestDTO.firstName());
        doctor.setLastName(requestDTO.lastName());
        doctor.setEmail(requestDTO.email());
        doctor.setPhone(requestDTO.phone());
        doctor.setSpecialization(requestDTO.specialization());
        doctor.setYearOfExperience(requestDTO.yearsOfExperience());
        doctor.setDepartment(department);

        Doctor savedDoctor = doctorRepository.save(doctor);

        return mapToResponse(savedDoctor);
    }

    // GET ALL DOCTORS
    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // GET DOCTOR BY ID
    public DoctorResponseDTO getDoctorById(Long id) {

        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return mapToResponse(doctor);
    }

    //FInd doctor by department

    public List<DoctorResponseDTO> getDoctorByDepartment(Long departmentId){
        List<Doctor> doctors = doctorRepository.findByDepartmentId(departmentId);

        return doctors.stream().map(this::mapToResponse).toList();
    }

    // COMMON MAPPER
    private DoctorResponseDTO mapToResponse(Doctor doctor) {
        return new DoctorResponseDTO(
                doctor.getId(),
                doctor.getFirstName(),
                doctor.getLastName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getSpecialization(),
                doctor.getYearOfExperience(),
                doctor.getDepartment().getName()
        );
    }
}