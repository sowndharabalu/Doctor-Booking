package com.balu.Doctor_Booking_App.feature.dto.authentication;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record RegisterRequest(
        @NotBlank(message = "Username not defined")
        String name,
        @NotBlank(message = "Email address should be added")
        @Email
        String email,
        @NotNull(message = "Password is not provided")
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s])\\S{8,}$", message = "Password should have minimum 8 characters, at-least one number, a special character, capital and small letter")
        String password
) {
}
