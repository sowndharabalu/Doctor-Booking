package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.Appointment;
import com.balu.Doctor_Booking_App.entity.Patient;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.AppointmentStatus;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.repository.AppointmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final SlotService slotService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientService patientService,
                              SlotService slotService) {
        this.appointmentRepository = appointmentRepository;
        this.patientService = patientService;
        this.slotService = slotService;
    }

    @Transactional
    public Appointment bookAppointment(Long patientId, Long slotId, Appointment app_reason) {
        Patient patient = patientService.getPatientById(patientId);
        Slot slot = slotService.getSlotById(slotId);
        String reason = app_reason.getReason();


        if(!slot.getStatus().equals(SlotStatus.AVAILABLE)) throw new ConflictException("Slot is already booked");

        slotService.updateSlotStatus(slot, SlotStatus.BOOKED);

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setSlot(slot);
        appointment.setReason(reason);
        appointment.setStatus(AppointmentStatus.BOOKED);
        appointment.setCreatedAt(LocalDateTime.now());

        return appointmentRepository.save(appointment);
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Appointment not found"));
    }

    @Transactional
    public Appointment cancelAppointment(Long id) {
        Appointment appointment = getAppointmentById(id);

        if(!appointment.getStatus().equals(AppointmentStatus.BOOKED)) throw new ConflictException("Appointment is not booked");

        appointment.setStatus(AppointmentStatus.CANCELLED);
        slotService.updateSlotStatus(appointment.getSlot(), SlotStatus.AVAILABLE);

        return appointmentRepository.save(appointment);
    }
}
