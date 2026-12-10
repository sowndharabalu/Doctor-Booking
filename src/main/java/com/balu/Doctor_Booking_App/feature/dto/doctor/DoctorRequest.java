package com.balu.Doctor_Booking_App.feature.dto.doctor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record DoctorRequest (
        @NotNull(message = "User Id can't be null")
        Long userId,
        @NotBlank(message = "Specialization must be mentioned")
        @Size(min = 3, max = 255, message = "Specialization length should be over 3 and under 25 characters")
        String specialization,
        @NotBlank
        @Size(min = 3, max = 255, message = "Qualification length should be over 3 and under 25 characters")
        String qualification,
        @PositiveOrZero(message = "Experience can't be negative")
        Integer yearsOfExperience) {
}
