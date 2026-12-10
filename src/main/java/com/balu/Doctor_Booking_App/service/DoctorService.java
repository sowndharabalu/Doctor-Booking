package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorRequest;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorResponse;
import com.balu.Doctor_Booking_App.feature.dto.doctor.UpdateRequest;
import com.balu.Doctor_Booking_App.feature.mapper.DoctorMapper;
import com.balu.Doctor_Booking_App.repository.DoctorRepository;
import com.balu.Doctor_Booking_App.repository.SlotRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final SlotRepository slotRepository;
    private final UserService userService;
    private final DoctorMapper mapper;
    public DoctorService(DoctorRepository doctorRepository,
                         UserService userService,
                         SlotRepository slotRepository,
                         DoctorMapper mapper) {
        this.doctorRepository = doctorRepository;
        this.userService = userService;
        this.slotRepository = slotRepository;
        this.mapper = mapper;
    }

    public DoctorResponse createDoctor(DoctorRequest request) {
        User user = userService.findUserById(request.userId());

        if (!user.getRole().equals(Role.ROLE_DOCTOR)) throw  new BadRequestException("The User is not a doctor");
        if(doctorRepository.existsByUserId(request.userId())) throw new ConflictException("The Doctor already exists");

        Doctor doctor = doctorRepository.save(mapper.toDoctor(request,user));

        return mapper.toResponse(doctor);
    }

    public Page<DoctorResponse> getAllDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable).map(mapper::toResponse);
    }

    public DoctorResponse getDoctorById(Long id){
        Doctor doctor = findDoctorById(id);

        return mapper.toResponse(doctor);
    }

    public DoctorResponse updateDoctor(Long id, UpdateRequest request) {
        Doctor exist = findDoctorById(id);

        Doctor doctor=doctorRepository.save(mapper.updateDoctor(request,exist));

        return mapper.toResponse(doctor);
    }

    public void deleteDoctorById(Long id){
        Long doc_id = getDoctorById(id).id();

        if(slotRepository.existsByDoctorId(id))
            throw new ConflictException("Doctor already appointed in a slot");

        doctorRepository.deleteById(doc_id);
    }

    public Doctor findDoctorById(Long id){
        return doctorRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("Doctor not found"));
    }
}
