package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.Patient;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    private final UserService userService;
    public PatientService(PatientRepository patientRepository,
                          UserService userService) {
        this.patientRepository = patientRepository;
        this.userService = userService;
    }

    public Patient createPatient(Long userId, Patient patient) {
        User user=userService.getUserById(userId);

        if(!user.getRole().equals(Role.PATIENT)) throw new BadRequestException("The User is not a patient");
        if(patientRepository.existsByUserId(userId)) throw new ConflictException("The Patient already exists");

        patient.setUser(user);
        return patientRepository.save(patient);
    }

    public Patient getPatientById(Long id){
        return patientRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Patient not found"));
    }

    public List<Patient> getAllPatients(){
        return patientRepository.findAll();
    }
}
