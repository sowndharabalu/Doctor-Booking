package com.balu.Doctor_Booking_App.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.balu.Doctor_Booking_App.enums.SlotStatus;
import com.balu.Doctor_Booking_App.feature.dto.slot.SlotRequest;
import com.balu.Doctor_Booking_App.feature.dto.slot.SlotResponse;
import com.balu.Doctor_Booking_App.service.SlotService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.SortDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/doctors")
@Tag(name = "Slot", description = "Slot management endpoints")
public class SlotController {
    private final SlotService slotService;

    public SlotController(SlotService slotService) {
        this.slotService = slotService;
    }

    @PostMapping("/{doctorId}/slots")
    @Operation(summary = "Add Slot")
    @ApiResponse(responseCode = "201", description = "Created")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SlotResponse> addSlot(@PathVariable Long doctorId,
                                                @Valid @RequestBody SlotRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(slotService.createSlot(doctorId, request));
    }

    @GetMapping("/{doctorId}/slots")
    @Operation(summary = "Get All Slots")
    @ApiResponse(responseCode = "200", description = "Successful response")
    public ResponseEntity<Page<SlotResponse>> getAllSlots(@PathVariable Long doctorId,
                                                          @RequestParam SlotStatus status,
                                                          @PageableDefault(page = 0, size = 10, sort = "date")
                                                          @SortDefault.SortDefaults({
                                                                  @SortDefault(sort = "date", direction = Sort.Direction.ASC),
                                                                  @SortDefault(sort = "startTime", direction = Sort.Direction.ASC)
                                                          }) Pageable pageable) {
        return ResponseEntity.status(HttpStatus.OK).body(slotService.getSlotsByDoctor(doctorId, status, pageable));
    }

}
