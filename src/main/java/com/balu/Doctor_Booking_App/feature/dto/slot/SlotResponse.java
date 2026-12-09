package com.balu.Doctor_Booking_App.feature.dto.slot;

import com.balu.Doctor_Booking_App.enums.SlotStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public record SlotResponse (Long id,
                            Long doctorId,
                            String doctorName,
                            LocalDate date,
                            LocalTime startTime,
                            LocalTime endTime,
                            SlotStatus status) {
}
