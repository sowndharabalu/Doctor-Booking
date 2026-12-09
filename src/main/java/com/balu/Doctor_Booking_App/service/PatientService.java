package com.balu.Doctor_Booking_App.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.balu.Doctor_Booking_App.entity.Patient;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.patient.PatientRequest;
import com.balu.Doctor_Booking_App.feature.dto.patient.PatientResponse;
import com.balu.Doctor_Booking_App.feature.mapper.PatientMapper;
import com.balu.Doctor_Booking_App.repository.PatientRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
@Tag(name = "Patient", description = "Patient API")
public class PatientService {
    private final PatientRepository patientRepository;
    private final UserService userService;
    private final PatientMapper mapper;
    public PatientService(PatientRepository patientRepository,
                          UserService userService,
                          PatientMapper mapper) {
        this.patientRepository = patientRepository;
        this.userService = userService;
        this.mapper = mapper;
    }

    @Operation(summary = "Create Patient")

    @ApiResponse(responseCode = "201", description = "Created")

    public PatientResponse createPatient(PatientRequest request) {
        User user=userService.findUserById(request.user_id());

        if(!user.getRole().equals(Role.PATIENT))
            throw new BadRequestException("The User is not a patient");
        if(patientRepository.existsByUserId(request.user_id()))
            throw new ConflictException("The Patient already exists");

        Patient patient = mapper.toPatient(request,user);

        return mapper.toResponse(patientRepository.save(patient));
    }

    @Operation(summary = "Get Patient By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public PatientResponse getPatientById(Long id){
        Patient patient = findPatientById(id);

        return mapper.toResponse(patient);
    }

    @Operation(summary = "Get All Patients")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Page<PatientResponse> getAllPatients(Pageable pageable){
        return patientRepository.findAll(pageable).map(mapper::toResponse);
    }

    @Operation(summary = "Find Patient By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Patient findPatientById(Long id){
        return patientRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Patient not found"));
    }
}
