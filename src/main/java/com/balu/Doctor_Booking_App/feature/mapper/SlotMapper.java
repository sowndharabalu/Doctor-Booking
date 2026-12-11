package com.balu.Doctor_Booking_App.feature.mapper;

import com.balu.Doctor_Booking_App.entity.Doctor;
import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.feature.dto.slot.SlotRequest;
import com.balu.Doctor_Booking_App.feature.dto.slot.SlotResponse;
import org.springframework.stereotype.Component;

@Component
public class SlotMapper {
    public Slot toSlot(SlotRequest request, Doctor doctor) {
        Slot slot = new Slot();
        slot.setDoctor(doctor);
        slot.setDate(request.date());
        slot.setStartTime(request.startTime());
        slot.setEndTime(request.endTime());

        return slot;
    }

    public SlotResponse toResponse(Slot slot) {
        Doctor doctor = slot.getDoctor();

        return new SlotResponse(slot.getId(),
                doctor.getId(),
                doctor.getUser().getUsername(),
                slot.getDate(),
                slot.getStartTime(),
                slot.getEndTime(),
                slot.getStatus()
        );
    }
}
