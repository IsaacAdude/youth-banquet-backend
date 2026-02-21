package com.example.youthbanquet.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
    name = "registrations",
    uniqueConstraints = @UniqueConstraint(columnNames = {"email", "firstName"})
)
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private int age;

    private String phoneNumber;

    private String email;

    private String attendance;

    private String churchName;
}