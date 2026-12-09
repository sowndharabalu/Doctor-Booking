package com.balu.Doctor_Booking_App.feature.dto.slot;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalTime;

public record SlotRequest (
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
        @FutureOrPresent(message = "Date can't be in past")
        @NotNull(message = "Date Should be mentioned")
        LocalDate date,
        @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
        @NotNull(message = "Start time should be mentioned")
        LocalTime startTime,
        @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
        @NotNull(message = "End should be mentioned")
        LocalTime endTime){
}
