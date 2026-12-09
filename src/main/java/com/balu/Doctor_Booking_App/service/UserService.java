package com.balu.Doctor_Booking_App.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.user.UserRequest;
import com.balu.Doctor_Booking_App.feature.dto.user.UserResponse;
import com.balu.Doctor_Booking_App.feature.mapper.UserMapper;
import com.balu.Doctor_Booking_App.repository.UserRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
@Tag(name = "User", description = "User API")
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper mapper;
    public UserService(UserRepository userRepository,
                       UserMapper mapper) {
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Operation(summary = "Create User")

    @ApiResponse(responseCode = "201", description = "Created")

    public UserResponse createUser(UserRequest request) {
        if(userRepository.existsByEmail(request.email()))
            throw new ConflictException("Email already exists");

        User user = mapper.toUser(request);

        return mapper.toResponse(userRepository.save(user));
    }

    @Operation(summary = "Get User By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public UserResponse getUserById(Long id) {
        User user = findUserById(id);

        return mapper.toResponse(user);
    }

    @Operation(summary = "Get All Users")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Page<UserResponse> getAllUsers(Pageable pageable) {
       return userRepository.findAll(pageable).map(mapper::toResponse);
    }

    @Operation(summary = "Find User By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("User id not found"));
    }
}
