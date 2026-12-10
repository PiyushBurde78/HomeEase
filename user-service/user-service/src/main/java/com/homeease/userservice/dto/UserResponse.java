package com.homeease.userservice.dto;


import java.time.LocalDateTime;

public record UserResponse
        (

        Long id,
        Long identityId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

        )
{
}
