package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    boolean existsByUserId(Long id);
}
