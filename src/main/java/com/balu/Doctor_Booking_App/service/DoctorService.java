package com.balu.Doctor_Booking_App.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorRequest;
import com.balu.Doctor_Booking_App.feature.dto.doctor.DoctorResponse;
import com.balu.Doctor_Booking_App.feature.mapper.DoctorMapper;
import com.balu.Doctor_Booking_App.repository.DoctorRepository;
import com.balu.Doctor_Booking_App.repository.SlotRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
@Tag(name = "Doctor", description = "Doctor API")
public class DoctorService {
    private final DoctorRepository doctorRepository;
    private final SlotRepository slotRepository;
    private final UserService userService;
    private final DoctorMapper mapper;
    public DoctorService(DoctorRepository doctorRepository, UserService userService,
                         SlotRepository slotRepository,
                         PatientService patientService,
                         DoctorMapper mapper) {
        this.doctorRepository = doctorRepository;
        this.userService = userService;
        this.slotRepository = slotRepository;
        this.mapper = mapper;
    }

    @Operation(summary = "Create Doctor")

    @ApiResponse(responseCode = "201", description = "Created")

    public DoctorResponse createDoctor(DoctorRequest request) {
        User user = userService.findUserById(request.user_id());

        if (!user.getRole().equals(Role.DOCTOR)) throw  new BadRequestException("The User is not a doctor");
        if(doctorRepository.existsByUserId(request.user_id())) throw new ConflictException("The Doctor already exists");

        Doctor doctor = doctorRepository.save(mapper.toDoctor(request,user));

        return mapper.toResponse(doctor);
    }

    @Operation(summary = "Get All Doctors")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Page<DoctorResponse> getAllDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable).map(mapper::toResponse);
    }

    @Operation(summary = "Get Doctor By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public DoctorResponse getDoctorById(Long id){
        Doctor doctor = findDoctorById(id);

        return mapper.toResponse(doctor);
    }

    @Operation(summary = "Update Doctor")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {
        Doctor exist = findDoctorById(id);

        Doctor doctor=doctorRepository.save(mapper.updateDoctor(request,exist));

        return mapper.toResponse(doctor);
    }

    @Operation(summary = "Delete Doctor By Id")

    @ApiResponse(responseCode = "204", description = "Deleted successfully")

    public void deleteDoctorById(Long id){
        Long doc_id = getDoctorById(id).id();

        if(slotRepository.existsByDoctorId(id))
            throw new ConflictException("Doctor already appointed in a slot");

        slotRepository.deleteById(doc_id);
    }

    @Operation(summary = "Find Doctor By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Doctor findDoctorById(Long id){
        return doctorRepository.findById(id).
                orElseThrow(()->new ResourceNotFoundException("Doctor not found"));
    }
}
