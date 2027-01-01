package com.ecommerce.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required field")
    @Size(min = 3, max = 25, message = "Name must be between 3 and 25 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is required field")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "Phone number is required field")
    @Column(unique = true)
    @Size(min = 10, max = 10, message = "Phone number must be 10 digits")
    private String phoneNumber;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
