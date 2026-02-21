package com.example.youthbanquet.repository;

import com.example.youthbanquet.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    // Spring Data JPA will automatically implement this
    boolean existsByEmailAndFirstName(String email, String firstName);

}