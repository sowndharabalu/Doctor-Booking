package com.balu.Doctor_Booking_App.feature.dto.user;

import com.balu.Doctor_Booking_App.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.Length;

public record UserRequest (
        @NotBlank(message = "Name is must be included")
        @Length(min = 2, max = 20, message = "Name length can't be under 2 or over 20")
        String name,
        @Email
        @NotBlank(message = "Email can't be empty")
        String email,
        @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s])\\S{8,}$", message = "Invalid password format")
        @NotNull(message = "Password can't be null")
        String password,
        @NotNull(message = "Role should be mentioned")
        Role role){
}
