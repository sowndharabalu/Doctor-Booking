package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SlotRepository extends JpaRepository<Slot, Long> {
    List<Slot> findByDoctorIdAndStatus(Long doctorId, SlotStatus status);
    List<Slot> findByDoctorId(Long doctorId);
    boolean existsByDoctorId(Long doctorId);
}
