package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.feature.dto.user.UserRequest;
import com.balu.Doctor_Booking_App.feature.dto.user.UserResponse;
import com.balu.Doctor_Booking_App.feature.mapper.UserMapper;
import com.balu.Doctor_Booking_App.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper mapper;

    public UserService(UserRepository userRepository,
                       UserMapper mapper,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }

    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByEmail(request.email()))
            throw new ConflictException("Email already exists");

        String password = passwordEncoder.encode(request.password());
        User user = mapper.toUser(request, password);

        return mapper.toResponse(userRepository.save(user));
    }

    public UserResponse getUserById(Long id) {
        User user = findUserById(id);

        return mapper.toResponse(user);
    }

    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(mapper::toResponse);
    }

    public UserResponse getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("user"));
        return mapper.toResponse(user);
    }

    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User id not found"));
    }

    public void createAdmin(String email, String password) {
        if (userRepository.existsByEmail(email)) return;

        User user = new User();
        user.setUsername("Default_Admin");
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.ROLE_ADMIN);

        userRepository.save(user);
    }
}
