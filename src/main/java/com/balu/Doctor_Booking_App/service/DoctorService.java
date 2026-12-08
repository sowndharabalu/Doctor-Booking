package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.repository.DoctorRepository;
import com.balu.Doctor_Booking_App.repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final SlotRepository slotRepository;
    private final UserService userService;
    public DoctorService(DoctorRepository doctorRepository, UserService userService,
                         SlotRepository slotRepository,
                         PatientService patientService) {
        this.doctorRepository = doctorRepository;
        this.userService = userService;
        this.slotRepository = slotRepository;
    }

    public Doctor createDoctor(Long userId, Doctor doctor) {
        User user = userService.getUserById(userId);

        if (!user.getRole().equals(Role.DOCTOR)) throw  new BadRequestException("The User is not a doctor");
        if(doctorRepository.existsByUserId(userId)) throw new ConflictException("The Doctor already exists");

        doctor.setUser(user);
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor getDoctorById(Long id){
        return doctorRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Doctor not found"));
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {
        Doctor exist = getDoctorById(id);

        exist.setSpecialization(doctor.getSpecialization());
        exist.setQualification(doctor.getQualification());
        exist.setYearsOfExperience(doctor.getYearsOfExperience());

        return doctorRepository.save(exist);
    }

    public void deleteDoctorById(Long id){
        Long doc_id = getDoctorById(id).getId();

        if(slotRepository.existsByDoctorId(id)) throw new ConflictException("Doctor already appointed in a slot");

        slotRepository.deleteById(doc_id);
    }
}
