package org.example.hospitalmanagementsystem.Services;

import lombok.RequiredArgsConstructor;
import org.example.hospitalmanagementsystem.Repositories.PatientRepository;
import org.example.hospitalmanagementsystem.Specifications.PatientSpecification;
import org.example.hospitalmanagementsystem.entities.Patient;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public Patient createPatient(Patient patient){

        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients(String firstName, String lastName,
            String gender, String bloodGroup, String address, String phone) {
        Specification<Patient> spec = PatientSpecification.withFilters(
                firstName, lastName, gender, bloodGroup, address, phone);
        return patientRepository.findAll(spec);
    }

    //Find patient by id
    public Patient getPatientById(Long id ){
        Patient patient = patientRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Patient not found"));

        return patient;
    }

    //Update patient
    public Patient updatePatient(Patient patient, Long id) {

        Patient patient1 = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        patient1.setFirstName(patient.getFirstName());
        patient1.setLastName(patient.getLastName());
        patient1.setDateOfBirth(patient.getDateOfBirth());
        patient1.setGender(patient.getGender());
        patient1.setAddress(patient.getAddress());
        patient1.setPhone(patient.getPhone());
        patient1.setEmail(patient.getEmail());
        patient1.setBloodGroup(patient.getBloodGroup());

        return patientRepository.save(patient1);
    }


    //delete patient

    public void deletePatient(Long id){
        patientRepository.deleteById(id);
    }
}

