package com.homeease.workerservice.dto;

import com.homeease.workerservice.entity.SkillCategory;
import com.homeease.workerservice.entity.AvailabilityStatus;
import com.homeease.workerservice.entity.VerificationStatus;
import java.time.LocalDateTime;


public record WorkerResponse

        (

        Long id,
        Long identityId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        SkillCategory skillCategory,
        Integer experienceYears,
        String city,
        Integer serviceRadiusKm,
        AvailabilityStatus availabilityStatus,
        VerificationStatus verificationStatus,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

)
{
}

