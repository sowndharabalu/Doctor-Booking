package com.balu.Doctor_Booking_App.feature.mapper;

import com.balu.Doctor_Booking_App.entity.Appointment;
import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.Patient;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.AppointmentStatus;
import com.balu.Doctor_Booking_App.feature.dto.appointment.AppointmentResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AppointmentMapper {

    public Appointment toAppointment(Patient patient, Slot slot, String reason) {
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setSlot(slot);
        appointment.setReason(reason);
        appointment.setStatus(AppointmentStatus.BOOKED);
        appointment.setCreatedAt(LocalDateTime.now());

        return appointment;
    }

    public AppointmentResponse toResponse(Appointment appointment) {
        Patient patient = appointment.getPatient();
        Slot slot = appointment.getSlot();
        Doctor doctor = slot.getDoctor();
        return new AppointmentResponse(
                appointment.getId(),
                patient.getUser().getUsername(),
                doctor.getUser().getUsername(),
                slot.getDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                appointment.getStatus(),
                appointment.getCreatedAt());
    }
}
