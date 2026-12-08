package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    Appointment findByPatientId(Long patient_id);
}
