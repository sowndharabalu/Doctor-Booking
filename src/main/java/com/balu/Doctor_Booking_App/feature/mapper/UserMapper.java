package com.balu.Doctor_Booking_App.feature.mapper;

import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.feature.dto.user.UserRequest;
import com.balu.Doctor_Booking_App.feature.dto.user.UserResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    private final PasswordEncoder bCrypt;
    public UserMapper(PasswordEncoder bCrypt) {
        this.bCrypt = bCrypt;
    }

    public User toUser(UserRequest request) {
        String password = bCrypt.encode(request.password());

        User user= new User();
        user.setUsername(request.name());
        user.setPassword(password);
        user.setEmail(request.email());
        user.setRole(request.role());

        return user;
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole());
    }
}
