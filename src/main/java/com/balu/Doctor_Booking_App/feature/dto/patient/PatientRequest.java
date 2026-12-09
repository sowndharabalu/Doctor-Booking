package com.balu.Doctor_Booking_App.feature.dto.patient;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record PatientRequest (
        @NotNull(message = "User Id can't be null")
        Long user_id,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        LocalDate dateOfBirth,
        @Pattern(regexp = "^\\d{10}$", message = "Phone number should be have 10 digits")
        String phone){
}
