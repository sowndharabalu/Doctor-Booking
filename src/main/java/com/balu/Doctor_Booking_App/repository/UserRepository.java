package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<User> findById(Long id);

    Page<User> findAll(Pageable pageable);

    boolean existsByRole(Role role);
}
