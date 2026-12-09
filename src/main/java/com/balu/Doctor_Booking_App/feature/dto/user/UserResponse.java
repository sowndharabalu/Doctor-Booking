package com.balu.Doctor_Booking_App.feature.dto.user;

import com.balu.Doctor_Booking_App.enums.Role;

public record UserResponse(Long id,
                           String name,
                           String email,
                           Role role) {
}
