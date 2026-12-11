package com.balu.Doctor_Booking_App.feature.dto.appointment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record AppointmentRequest(
        @NotNull(message = "Slot id can't be null")
        Long slotId,
        @NotBlank(message = "reason not to be empty")
        @Length(min = 3, max = 255, message = "Reason length should be over 3 and under 25 characters")
        String reason) {
}
