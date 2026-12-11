package com.balu.Doctor_Booking_App.feature.dto.authentication;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record LoginRequest(
        @NotBlank(message = "Email address should be added")
        @Email
        String email,
        @NotBlank(message = "Password is not provided")
        String password
) {
}
