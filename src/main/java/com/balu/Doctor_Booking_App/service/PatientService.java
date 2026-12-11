package com.balu.Doctor_Booking_App.service;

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
import com.balu.Doctor_Booking_App.security.CurrentUserService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final UserService userService;
    private final PatientMapper mapper;
    private final CurrentUserService currentUser;

    public PatientService(PatientRepository patientRepository,
                          UserService userService,
                          PatientMapper mapper,
                          CurrentUserService currentUser) {
        this.patientRepository = patientRepository;
        this.userService = userService;
        this.mapper = mapper;
        this.currentUser = currentUser;
    }

    public PatientResponse createPatient(PatientRequest request) {
        User user = currentUser.getCurrentUser();

        if (!user.getRole().equals(Role.ROLE_PATIENT))
            throw new BadRequestException("The User is not a patient");
        if (patientRepository.existsByUserEmail(currentUser.getCurrentEmail()))
            throw new ConflictException("The Patient already exists");

        Patient patient = mapper.toPatient(request, user);

        return mapper.toResponse(patientRepository.save(patient));
    }

    public PatientResponse getPatientById(Long id) {
        Patient patient = findPatientById(id);

        boolean isOwner = patient.getUser().getEmail().equals(currentUser.getCurrentEmail());

        if (!currentUser.isAdmin() && !isOwner && !currentUser.isDoctor()) {
            throw new AccessDeniedException("Access is denied");
        }

        return mapper.toResponse(patient);
    }

    public Page<PatientResponse> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable).map(mapper::toResponse);
    }

    public Patient findPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
    }

    public Patient findPatientByEmail(String email) {
        return patientRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
    }
}
