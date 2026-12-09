package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    Page<Appointment> findAllByPatientId(Long patient_id, Pageable pageable);
}
