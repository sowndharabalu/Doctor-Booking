package com.balu.Doctor_Booking_App.controller;

import com.balu.Doctor_Booking_App.feature.dto.doctor.UpdateRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorRequest;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorResponse;
import com.balu.Doctor_Booking_App.service.DoctorService;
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
@RequestMapping("/api/doctors")
@Tag(name = "Doctor", description = "Doctor management endpoints")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }


    @PostMapping
    @Operation(summary = "Create Doctor")
    @ApiResponse(responseCode = "201", description = "Created")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DoctorResponse> createDoctor(@Valid @RequestBody DoctorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(doctorService.createDoctor(request));
    }

    @GetMapping
    @Operation(summary = "Get All Doctors")
    @ApiResponse(responseCode = "200", description = "Successful response")
    public ResponseEntity<Page<DoctorResponse>> getAllDoctors(@PageableDefault(page = 0, size = 10, sort = "specialization", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(doctorService.getAllDoctors(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Doctor By Id")
    @ApiResponse(responseCode = "200", description = "Successful response")
    public ResponseEntity<DoctorResponse> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Doctor")
    @ApiResponse(responseCode = "200", description = "Successful response")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DoctorResponse> updateDoctor(@PathVariable Long id,
                                                       @Valid @RequestBody UpdateRequest request) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Doctor")
    @ApiResponse(responseCode = "204", description = "Deleted successfully")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctorById(id);
        return ResponseEntity.noContent().build();
    }
}
