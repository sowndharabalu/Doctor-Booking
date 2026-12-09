package com.balu.Doctor_Booking_App.feature.mapper;

import com.balu.Doctor_Booking_App.entity.Patient;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.feature.dto.patient.PatientRequest;
import com.balu.Doctor_Booking_App.feature.dto.patient.PatientResponse;
import org.springframework.stereotype.Component;

@Component
public class PatientMapper {
    public Patient toPatient(PatientRequest request, User user) {
        Patient patient = new Patient();
        patient.setUser(user);
        patient.setDateOfBirth(request.dateOfBirth());
        patient.setPhone(request.phone());

        return patient;
    }

    public PatientResponse toResponse(Patient patient) {
        User user = patient.getUser();

        return new PatientResponse(patient.getId(),
                user.getId(),
                user.getUsername(),
                patient.getDateOfBirth(),
                patient.getPhone());
    }

    public Patient updatePatient(PatientRequest request, Patient patient) {
        patient.setDateOfBirth(request.dateOfBirth());
        patient.setPhone(request.phone());

        return patient;
    }
}
