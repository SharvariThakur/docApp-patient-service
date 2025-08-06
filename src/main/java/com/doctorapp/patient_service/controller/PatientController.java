package com.doctorapp.patient_service.controller;


import com.doctorapp.patient_service.dto.PatientDto;
import com.doctorapp.patient_service.entity.Patient;
import com.doctorapp.patient_service.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patient")
public class PatientController {
    @Autowired
    PatientService service;

    @PostMapping("/register")
    public Patient register(@RequestBody PatientDto dto) {
        return service.register(dto);
    }

    @PostMapping("/login")
    public Map<String, Serializable> login(@RequestBody Map<String, String> credentials) {
        return service.login(credentials.get("email"), credentials.get("password"))
                .map(p -> Map.of("status", "success", "patient", p))
                .orElse(Map.of("status", "fail", "message", "Invalid credentials"));
    }

    @GetMapping
    public List<Patient> getAll() {
        return service.getAllPatients();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getById(@PathVariable Long id) {
        return service.getPatientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/info")
    public String getDetail()
    {
        return "Hello";
    }
}
