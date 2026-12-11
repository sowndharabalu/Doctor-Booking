package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    boolean existsByUserId(Long id);

    Page<Patient> findAll(Pageable pageable);

    Optional<Patient> findByUserEmail(String email);

    boolean existsByUserEmail(String email);
}
