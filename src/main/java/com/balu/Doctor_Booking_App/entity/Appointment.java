package com.balu.Doctor_Booking_App.entity;

import com.balu.Doctor_Booking_App.enums.AppointmentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @NotNull
    private Patient patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @NotNull
    private Slot slot;

    private String reason;

    @Enumerated(EnumType.STRING)
    @NotNull
    private AppointmentStatus status;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @NotNull
    private LocalDateTime createdAt;

    public Appointment() {
    }

    public Appointment(Long id, Patient patient, Slot slot, AppointmentStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.patient = patient;
        this.slot = slot;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Slot getSlot() {
        return slot;
    }

    public Patient getPatient() {
        return patient;
    }

    public String getReason() {
        return reason;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setSlot(Slot slot) {
        this.slot = slot;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}
