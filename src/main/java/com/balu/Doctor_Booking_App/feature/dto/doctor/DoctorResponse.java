package com.balu.Doctor_Booking_App.feature.dto.doctor;

public record DoctorResponse (Long id,
                              Long user_id,
                              String name,
                              String specialization,
                              String qualification,
                              Integer yearsOfExperience){
}
