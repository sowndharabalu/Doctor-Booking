package com.balu.Doctor_Booking_App.feature.dto.patient;

import java.time.LocalDate;

public record PatientResponse (Long id,
                               Long user_id,
                               String name,
                               LocalDate dateOfBirth,
                               String phone){
}
