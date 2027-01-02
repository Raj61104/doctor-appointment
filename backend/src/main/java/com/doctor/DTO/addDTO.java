package com.doctor.DTO;

import com.doctor.Entities.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record addDTO(

    @NotBlank(message = "Name cannot be empty")
    @Size(max = 50, message = "Name cannot exceed 50 characters")
    String name,

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Enter a valid email")
    @Size(max = 30)
    String email,

    @NotBlank(message = "Password cannot be empty")
    @Size(min = 8, max = 50, message = "Password must be 8-50 characters")
    String password,

    @NotBlank(message = "Phone number cannot be empty")
    @Pattern(regexp = "^[0-9]{10}$",
             message = "Phone number must contain exactly 10 digits")
    String phoneNo,

    @NotNull(message = "Role cannot be empty")
    Role role

) {}