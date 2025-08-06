package com.doctorapp.patient_service.service;


import com.doctorapp.patient_service.dto.PatientDto;
import com.doctorapp.patient_service.entity.Patient;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public interface  PatientService {

    Patient register(PatientDto dto);

    Optional<Patient> login(String email, String password);
    List<Patient> getAllPatients();
    Optional<Patient> getPatientById(Long id);
}
