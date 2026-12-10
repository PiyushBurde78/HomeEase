package com.homeease.userservice.service;

import com.homeease.userservice.dto.CreateUserRequest;
import com.homeease.userservice.dto.UpdateUserRequest;
import com.homeease.userservice.dto.UserResponse;
import com.homeease.userservice.entity.UserProfile;
import com.homeease.userservice.exception.DuplicateResourceException;
import com.homeease.userservice.exception.ResourceNotFoundException;
import com.homeease.userservice.repository.UserProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;



@Service
@Transactional
public class UserProfileService
{

    private final UserProfileRepository userProfileRepository;

    public UserProfileService(UserProfileRepository userProfileRepository)
    {
        this.userProfileRepository = userProfileRepository;
    }

    // Create user profile
    public UserResponse createUser(CreateUserRequest request)
    {

        if (userProfileRepository.existsByIdentityId(request.identityId()))
        {
            throw new DuplicateResourceException(
                    "Profile already exists for this identity"
            );
        }

        if (userProfileRepository.existsByEmail(request.email()))
        {
            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }

        UserProfile user = new UserProfile();

        user.setIdentityId(request.identityId());
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber());

        UserProfile savedUser = userProfileRepository.save(user);

        return mapToResponse(savedUser);
    }

    // Get user by profile ID
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id)
    {

        UserProfile user = userProfileRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + id
                        ));

        return mapToResponse(user);
    }

    // Get all users
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers()
    {

        return userProfileRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get user by Identity ID
    @Transactional(readOnly = true)
    public UserResponse getUserByIdentityId(Long identityId)
    {

        UserProfile user = userProfileRepository
                .findByIdentityId(identityId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found for identity ID: " + identityId
                        ));

        return mapToResponse(user);
    }

    // Update user profile
    public UserResponse updateUser(
            Long id,
            UpdateUserRequest request
    ) {

        UserProfile user = userProfileRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + id
                        ));

        if (userProfileRepository.existsByEmailAndIdNot(
                request.email(), id)) {
            throw new DuplicateResourceException(
                    "Email already exists"
            );
        }

        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber());

        UserProfile updatedUser = userProfileRepository.save(user);

        return mapToResponse(updatedUser);
    }

    // Delete user profile
    public void deleteUser(Long id) {

        UserProfile user = userProfileRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with ID: " + id
                        ));

        userProfileRepository.delete(user);
    }

    // Convert entity to response DTO
    private UserResponse mapToResponse(UserProfile user) {

        return new UserResponse(
                user.getId(),
                user.getIdentityId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}