package com.balu.Doctor_Booking_App.service;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.slot.SlotRequest;
import com.balu.Doctor_Booking_App.feature.dto.slot.SlotResponse;
import com.balu.Doctor_Booking_App.feature.mapper.SlotMapper;
import com.balu.Doctor_Booking_App.repository.SlotRepository;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

@Service
@Tag(name = "Slot", description = "Slot API")
public class SlotService {
    private final SlotRepository slotRepository;
    private final DoctorService doctorService;
    private final SlotMapper mapper;
    public SlotService(SlotRepository slotRepository,
                       DoctorService doctorService,
                       SlotMapper mapper) {
        this.slotRepository = slotRepository;
        this.doctorService = doctorService;
        this.mapper = mapper;
    }

    @Operation(summary = "Create Slot")

    @ApiResponse(responseCode = "201", description = "Created")

    public SlotResponse createSlot(Long docId, SlotRequest request){
        Doctor doctor=doctorService.findDoctorById(docId);

        if(request.endTime().isBefore(request.startTime()))
            throw new BadRequestException("Slot end time cannot be before start time");
        if(request.date().isBefore(LocalDate.now()))
            throw new BadRequestException("Slot date cannot be before form today");

        Slot slot = mapper.toSlot(request,doctor);

        return mapper.toResponse(slotRepository.save(slot));
    }

    @Operation(summary = "Get Slot By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public SlotResponse getSlotById(Long slotId){
        Slot slot = findSlotById(slotId);

        return mapper.toResponse(slot);
    }

    @Operation(summary = "Get Slots By Doctor")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Page<SlotResponse> getSlotsByDoctor(Long doctorId,
                                               SlotStatus status,
                                               Pageable pageable){
        if(!slotRepository.existsByDoctorId(doctorId))
            throw new ResourceNotFoundException("The doctor does not exist");

        Page<SlotResponse> responses;
        if(status  != null){
            responses = slotRepository.findByDoctorIdAndStatus(doctorId,status,pageable)
                    .map(mapper::toResponse);
        }else {
            responses=slotRepository.findByDoctorId(doctorId,pageable)
                    .map(mapper::toResponse);

        }
        return responses;
    }

    @Operation(summary = "Update Slot Status")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public SlotResponse updateSlotStatus(Slot slot, SlotStatus status){
        slot.setStatus(status);

        return mapper.toResponse(slotRepository.save(slot));
    }

    @Operation(summary = "Find Slot By Id")

    @ApiResponse(responseCode = "200", description = "Successful response")

    public Slot findSlotById(Long slotId){
        return slotRepository.findById(slotId)
                .orElseThrow(() -> new ResourceNotFoundException("Slot not found"));
    }
}