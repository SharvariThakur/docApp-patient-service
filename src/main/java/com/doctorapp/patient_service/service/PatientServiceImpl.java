package com.doctorapp.patient_service.service;

import com.doctorapp.patient_service.dto.PatientDto;
import com.doctorapp.patient_service.entity.Patient;
import com.doctorapp.patient_service.repositorty.PatientRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientService {
    @Autowired
    PatientRepository repo;

    @Override
    public Patient register(PatientDto dto) {
        Patient patient = new Patient();
        BeanUtils.copyProperties(dto, patient);
        return repo.save(patient);
    }

    @Override
    public Optional<Patient> login(String email, String password) {
         return repo.findByEmail(email)
                .filter(p -> p.getPassword().equals(password));
    }

    @Override
    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    @Override
    public Optional<Patient> getPatientById(Long id) {
        return repo.findById(id);
    }
}