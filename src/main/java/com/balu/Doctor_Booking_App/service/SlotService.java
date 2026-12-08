package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import com.balu.Doctor_Booking_App.exception.BadRequestException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.repository.SlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SlotService {
    private final SlotRepository slotRepository;
    private final DoctorService doctorService;
    public SlotService(SlotRepository slotRepository,
                       DoctorService doctorService) {
        this.slotRepository = slotRepository;
        this.doctorService = doctorService;
    }

    public Slot createSlot(Long docId, Slot slot){
        Doctor doctor=doctorService.getDoctorById(docId);

        if(slot.getEndTime().isBefore(slot.getStartTime())) throw new BadRequestException("Slot end time cannot be before start time");
        if(slot.getDate().isBefore(LocalDate.now())) throw new BadRequestException("Slot date cannot be before form today");

        slot.setDoctor(doctor);
        slot.setStatus(SlotStatus.AVAILABLE);

        return slotRepository.save(slot);
    }

    public Slot getSlotById(Long slotId){
        return slotRepository.findById(slotId).orElseThrow(()->new ResourceNotFoundException("Slot not found"));
    }

    public List<Slot> getSlotsByDoctor(Long doctorId, SlotStatus status){
        if(!slotRepository.existsByDoctorId(doctorId)) throw new ResourceNotFoundException("The doctor does not exist");

        if(status  != null){
            return slotRepository.findByDoctorIdAndStatus(doctorId,status);
        }else {
            return slotRepository.findByDoctorId(doctorId);
        }
    }

    public Slot updateSlotStatus(Slot slot, SlotStatus status){
        slot.setStatus(status);

        return slotRepository.save(slot);
    }
}