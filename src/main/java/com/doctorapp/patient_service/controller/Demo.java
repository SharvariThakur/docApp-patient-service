package com.doctorapp.patient_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Demo {
    @GetMapping("/getName")
    public String getNameDemo()
    {
        return "Hello Pratik";
    }
}
