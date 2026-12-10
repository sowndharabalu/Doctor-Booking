package com.balu.Doctor_Booking_App.feature.dto.authentication;

import com.balu.Doctor_Booking_App.enums.Role;


public record AuthResponse (
        String token,
        String tokenType,
        Long expiresInSec,
        String email,
        Role role
){
}
