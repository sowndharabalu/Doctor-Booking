package com.balu.Doctor_Booking_App.controller;

import com.balu.Doctor_Booking_App.feature.dto.appointment.AppointmentRequest;
import com.balu.Doctor_Booking_App.feature.dto.appointment.AppointmentResponse;
import com.balu.Doctor_Booking_App.service.AppointmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api")
@Tag(name = "Appointment", description = "Appointment API")
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @PostMapping("/appointments")
    @Operation(summary = "Create Appointment")
    @ApiResponse(responseCode = "201", description = "Created")
    @PreAuthorize("hasRole('PATIENT')")
    public ResponseEntity<AppointmentResponse> createAppointment(@Valid @RequestBody AppointmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(appointmentService.bookAppointment(request));
    }

    @GetMapping("/appointments/{id}")
    @Operation(summary = "Get Appointment By Id")
    @ApiResponse(responseCode = "200", description = "Successful response")
    public ResponseEntity<AppointmentResponse> getAppointmentById(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id));
    }

    @GetMapping("patients/{patientId}/appointments")
    @Operation(summary = "Get Appointments By Patient Id")
    @ApiResponse(responseCode = "200", description = "Successful response")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<AppointmentResponse>> getAppointmentsByPatientId(@PathVariable Long patientId,
                                                                                @PageableDefault(page = 0, size = 10, sort = "createdAt", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(appointmentService.getAppointmentsByPatient(patientId, pageable));
    }

    @PutMapping("/appointments/{id}/cancel")
    @Operation(summary = "Cancel Appointment")
    @ApiResponse(responseCode = "200", description = "Successful response")
    public ResponseEntity<AppointmentResponse> cancelAppointment(@PathVariable Long id) {
        return ResponseEntity.ok(appointmentService.cancelAppointment(id));
    }
}
