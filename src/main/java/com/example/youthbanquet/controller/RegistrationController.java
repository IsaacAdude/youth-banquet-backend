package com.example.youthbanquet.controller;

import com.example.youthbanquet.dto.RegistrationRequest;
import com.example.youthbanquet.model.Registration;
import com.example.youthbanquet.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "*")
public class RegistrationController {

    private final RegistrationService service;

    public RegistrationController(RegistrationService service) {
        this.service = service;
    }

    @PostMapping
    public Registration register(@Valid @RequestBody RegistrationRequest request) {
        return service.register(request);
    }
}