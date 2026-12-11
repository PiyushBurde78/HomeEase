package com.homeease.workerservice.dto;

import com.homeease.workerservice.entity.SkillCategory;
import jakarta.validation.constraints.*;


public record CreateWorkerRequest
        (

        @NotNull(message = "Identity ID is required")
        @Positive(message = "Identity ID must be positive")
        Long identityId,

        @NotBlank(message = "First name is required")
        @Size(max = 50, message = "First name cannot exceed 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 50, message = "Last name cannot exceed 50 characters")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Please provide a valid email")
        @Size(max = 100, message = "Email cannot exceed 100 characters")
        String email,

        @NotBlank(message = "Phone number is required")
        @Pattern(
                regexp = "^\\+?[0-9]{10,15}$",
                message = "Phone number must contain 10 to 15 digits"
        )
        String phoneNumber,

        @NotNull(message = "Skill category is required")
        SkillCategory skillCategory,

        @NotNull(message = "Experience is required")
        @Min(value = 0, message = "Experience cannot be negative")
        @Max(value = 60, message = "Experience cannot exceed 60 years")
        Integer experienceYears,

        @NotBlank(message = "City is required")
        @Size(max = 100, message = "City cannot exceed 100 characters")
        String city,

        @NotNull(message = "Service radius is required")
        @Min(value = 1, message = "Service radius must be at least 1 km")
        @Max(value = 100, message = "Service radius cannot exceed 100 km")
        Integer serviceRadiusKm

)
{
}

