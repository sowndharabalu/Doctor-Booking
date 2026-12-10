package com.balu.Doctor_Booking_App.service;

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

    public SlotResponse createSlot(Long docId, SlotRequest request){
        Doctor doctor=doctorService.findDoctorById(docId);

        if(!request.endTime().isAfter(request.startTime()))
            throw new BadRequestException("Slot end time cannot be before start time");
        if(request.date().isBefore(LocalDate.now()))
            throw new BadRequestException("Slot date cannot be before form today");

        Slot slot = mapper.toSlot(request,doctor);

        return mapper.toResponse(slotRepository.save(slot));
    }

    public SlotResponse getSlotById(Long slotId){
        Slot slot = findSlotById(slotId);

        return mapper.toResponse(slot);
    }

    public Page<SlotResponse> getSlotsByDoctor(Long doctorId,
                                               SlotStatus status,
                                               Pageable pageable){
        doctorService.findDoctorById(doctorId);

        Page<Slot> responses= (status!=null)
                ? slotRepository.findByDoctorIdAndStatus(doctorId,status,pageable)
                : slotRepository.findByDoctorId(doctorId,pageable);

        return responses.map(mapper::toResponse);
    }

    public SlotResponse updateSlotStatus(Slot slot, SlotStatus status){
        slot.setStatus(status);

        return mapper.toResponse(slotRepository.save(slot));
    }

    public Slot findSlotById(Long slotId){
        return slotRepository.findById(slotId)
                .orElseThrow(() -> new ResourceNotFoundException("Slot not found"));
    }
}