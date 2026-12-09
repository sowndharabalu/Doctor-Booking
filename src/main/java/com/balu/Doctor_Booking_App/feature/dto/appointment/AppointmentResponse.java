package com.balu.Doctor_Booking_App.feature.dto.appointment;

import com.balu.Doctor_Booking_App.enums.AppointmentStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record AppointmentResponse(Long id,
                                  String patientName,
                                  String doctorName,
                                  LocalDate date,
                                  LocalTime startTime,
                                  LocalTime endTime,
                                  AppointmentStatus status,
                                  LocalDateTime createdAt) {
}
