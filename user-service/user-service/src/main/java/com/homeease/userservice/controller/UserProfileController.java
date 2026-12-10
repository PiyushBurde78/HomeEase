package com.homeease.userservice.controller;


import com.homeease.userservice.dto.CreateUserRequest;
import com.homeease.userservice.dto.UpdateUserRequest;
import com.homeease.userservice.dto.UserResponse;
import com.homeease.userservice.service.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/users")
public class UserProfileController
{

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService)
    {
        this.userProfileService = userProfileService;
    }

    // Create user profile
    @PostMapping
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request)
    {

        UserResponse response = userProfileService.createUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userProfileService.getUserById(id)
        );
    }

    // Get all users
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        return ResponseEntity.ok(
                userProfileService.getAllUsers()
        );
    }

    // Get user by Identity ID
    @GetMapping("/identity/{identityId}")
    public ResponseEntity<UserResponse> getUserByIdentityId(
            @PathVariable Long identityId) {

        return ResponseEntity.ok(
                userProfileService.getUserByIdentityId(identityId)
        );
    }

    // Update user
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(
                userProfileService.updateUser(id, request)
        );
    }

    // Delete user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id) {

        userProfileService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }
}

