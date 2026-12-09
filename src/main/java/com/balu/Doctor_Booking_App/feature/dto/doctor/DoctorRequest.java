package com.balu.Doctor_Booking_App.feature.dto.doctor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.Length;

public record DoctorRequest (
        @NotNull(message = "User Id can't be null")
        Long user_id,
        @NotBlank(message = "Specialization must be mentioned")
        @Length(min = 3, max = 25, message = "Specialization length should be over 3 and under 25 characters")
        String specialization,
        @NotBlank
        @Length(min = 3, max = 25, message = "Qualification length should be over 3 and under 25 characters")
        String qualification,
        @PositiveOrZero(message = "Experience can't be negative")
        Integer yearsOfExperience) {
}
