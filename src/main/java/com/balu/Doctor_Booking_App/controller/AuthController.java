package com.balu.Doctor_Booking_App.controller;

import com.balu.Doctor_Booking_App.feature.dto.authentication.AuthResponse;
import com.balu.Doctor_Booking_App.feature.dto.authentication.LoginRequest;
import com.balu.Doctor_Booking_App.feature.dto.authentication.RegisterRequest;
import com.balu.Doctor_Booking_App.feature.dto.user.UserResponse;
import com.balu.Doctor_Booking_App.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @Operation(summary = "Create User")
    @ApiResponse(responseCode = "201", description = "Created")
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.register(request));
    }

    @Operation(summary = "Login User")
    @ApiResponse(responseCode = "200", description = "Authenticated")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.status(HttpStatus.OK).body(service.login(request));
    }
}
