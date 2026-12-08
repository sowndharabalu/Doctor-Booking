package com.balu.Doctor_Booking_App.controller;

import com.balu.Doctor_Booking_App.entity.Slot;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import com.balu.Doctor_Booking_App.service.SlotService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/slots/doctors")
public class SlotController {
    private final SlotService slotService;
    public SlotController(SlotService slotService){
        this.slotService = slotService;
    }

    @PostMapping("/{doctorId}/slots")
    public ResponseEntity<Slot> addSlot(@PathVariable Long doctorId, @RequestBody Slot slot){
        return ResponseEntity.status(HttpStatus.CREATED).body(slotService.createSlot(doctorId, slot));
    }

    @GetMapping("/{doctorId}/slots")
    public ResponseEntity<List<Slot>> getAllSlots(@PathVariable Long doctorId, @RequestParam SlotStatus status){
        return ResponseEntity.ok(slotService.getSlotsByDoctor(doctorId, status));
    }
}
