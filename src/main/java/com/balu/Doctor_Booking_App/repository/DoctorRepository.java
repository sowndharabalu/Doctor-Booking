package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    boolean existsByUserId(Long id);

    Page<Doctor> findAll(Pageable pageable);

    Optional<Doctor> findByUserEmail(String email);
}
