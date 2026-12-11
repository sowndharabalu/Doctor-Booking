package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.feature.dto.authentication.AuthResponse;
import com.balu.Doctor_Booking_App.feature.dto.authentication.LoginRequest;
import com.balu.Doctor_Booking_App.feature.dto.authentication.RegisterRequest;
import com.balu.Doctor_Booking_App.feature.dto.user.UserRequest;
import com.balu.Doctor_Booking_App.feature.dto.user.UserResponse;
import com.balu.Doctor_Booking_App.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserService userservice;
    private final AuthenticationManager manager;
    private final JwtService jwtService;

    public AuthService(UserService userservice,
                       AuthenticationManager manager,
                       JwtService jwtService) {
        this.userservice = userservice;
        this.manager = manager;
        this.jwtService = jwtService;
    }

    public UserResponse register(RegisterRequest request) {
        UserRequest userRequest = new UserRequest(
                request.name(),
                request.email(),
                request.password(),
                Role.ROLE_PATIENT
        );

        return userservice.createUser(userRequest);
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = manager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));

        UserDetails user = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        Role role = jwtService.extractRole(token);
        Long expirationSec = jwtService.getExpirationSec();

        return new AuthResponse(
                token,
                "Bearer",
                expirationSec,
                user.getUsername(),
                role
        );
    }
}
