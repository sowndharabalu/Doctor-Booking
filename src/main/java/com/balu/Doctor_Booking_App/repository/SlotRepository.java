package com.balu.Doctor_Booking_App.repository;

import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;

public interface SlotRepository extends JpaRepository<Slot, Long> {
    Page<Slot> findByDoctorIdAndStatus(Long doctorId, SlotStatus status, Pageable pageable);
    Page<Slot> findByDoctorId(Long doctorId,Pageable pageable);
    boolean existsByDoctorId(Long doctorId);
}
