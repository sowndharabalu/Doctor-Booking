package com.balu.Doctor_Booking_App.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.balu.Doctor_Booking_App.entity.Appointment;
import com.balu.Doctor_Booking_App.entity.Patient;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.AppointmentStatus;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.appointment.AppointmentRequest;
import com.balu.Doctor_Booking_App.feature.dto.appointment.AppointmentResponse;
import com.balu.Doctor_Booking_App.feature.mapper.AppointmentMapper;
import com.balu.Doctor_Booking_App.repository.AppointmentRepository;
import jakarta.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
@Tag(name = "Appointment", description = "Appointment API")
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final SlotService slotService;
    private final AppointmentMapper mapper;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientService patientService,
                              SlotService slotService,
                              AppointmentMapper mapper) {
        this.appointmentRepository = appointmentRepository;
        this.patientService = patientService;
        this.slotService = slotService;
        this.mapper = mapper;
    }

    @Transactional
    @Operation(summary = "Book Appointment")
    @ApiResponse(responseCode = "201", description = "Created")
    public AppointmentResponse bookAppointment(AppointmentRequest request) {
        Patient patient = patientService.findPatientById(request.patientId());
        Slot slot = slotService.findSlotById(request.slotId());
        String reason = request.reason();

        if(!slot.getStatus().equals(SlotStatus.AVAILABLE))
            throw new ConflictException("Slot is already booked");

        slotService.updateSlotStatus(slot, SlotStatus.BOOKED);
        Appointment appointment = appointmentRepository
                .save(mapper.toAppointment(patient, slot, reason));

        return mapper.toResponse(appointment);
    }

    @Operation(summary = "Get Appointment By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = findAppointmentById(id);

        return mapper.toResponse(appointment);
    }

    @Transactional
    @Operation(summary = "Cancel Appointment")
    @ApiResponse(responseCode = "200", description = "Successful response")
    public AppointmentResponse cancelAppointment(Long id) {
        Appointment appointment = findAppointmentById(id);

        if(!appointment.getStatus().equals(AppointmentStatus.BOOKED)) throw new ConflictException("Appointment is not booked");

        appointment.setStatus(AppointmentStatus.CANCELLED);
        slotService.updateSlotStatus(appointment.getSlot(), SlotStatus.AVAILABLE);

        return mapper.toResponse(appointmentRepository.save(appointment));
    }

    @Operation(summary = "Get Appointments By Patient")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Page<AppointmentResponse> getAppointmentsByPatient(Long patientId, Pageable pageable) {
        return appointmentRepository.findAllByPatientId(patientId,pageable)
                .map(mapper::toResponse);
    }

    @Operation(summary = "Find Appointment By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Appointment findAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Appointment not found"));
    }
}
