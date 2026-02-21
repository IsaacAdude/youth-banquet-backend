package com.example.youthbanquet.service;

import com.example.youthbanquet.dto.RegistrationRequest;
import com.example.youthbanquet.model.Registration;
import com.example.youthbanquet.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final RegistrationRepository repository;

    public RegistrationService(RegistrationRepository repository) {
        this.repository = repository;
    }

    public Registration register(RegistrationRequest request) {

        boolean exists = repository
                .existsByEmailAndFirstName(
                        request.getEmail(),
                        request.getFirstName()
                );

        if (exists) {
            throw new RuntimeException(
                "This person is already registered with this email."
            );
        }

        Registration registration = Registration.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .age(request.getAge())
                .phoneNumber(request.getPhoneNumber())
                .email(request.getEmail())
                .attendance(request.getAttendance())
                .churchName(request.getChurchName())
                .build();

        return repository.save(registration);
    }
}