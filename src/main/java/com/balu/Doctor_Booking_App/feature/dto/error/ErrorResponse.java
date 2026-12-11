package com.balu.Doctor_Booking_App.feature.dto.error;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        Instant timeStamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> fieldErrors) {
}
