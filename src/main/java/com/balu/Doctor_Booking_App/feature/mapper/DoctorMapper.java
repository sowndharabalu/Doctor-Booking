package com.balu.Doctor_Booking_App.feature.mapper;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorRequest;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorResponse;
import com.balu.Doctor_Booking_App.feature.dto.doctor.UpdateRequest;
import org.springframework.stereotype.Component;

@Component
public class DoctorMapper {

    public Doctor toDoctor(DoctorRequest request, User user) {
        Doctor doctor = new Doctor();
        doctor.setUser(user);
        doctor.setSpecialization(request.specialization());
        doctor.setQualification(request.qualification());
        doctor.setYearsOfExperience(request.yearsOfExperience());

        return doctor;
    }

    public DoctorResponse toResponse(Doctor doctor) {
        User user = doctor.getUser();

        return new DoctorResponse(doctor.getId(),
                user.getId(),
                user.getUsername(),
                doctor.getSpecialization(),
                doctor.getQualification(),
                doctor.getYearsOfExperience()
        );
    }

    public Doctor updateDoctor(UpdateRequest request, Doctor doctor) {
        doctor.setYearsOfExperience(request.yearsOfExperience());
        doctor.setSpecialization(request.specialization());
        doctor.setQualification(request.qualification());

        return doctor;
    }
}
