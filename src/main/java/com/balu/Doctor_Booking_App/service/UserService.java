package com.balu.Doctor_Booking_App.service;

import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.exception.ConflictException;
import com.balu.Doctor_Booking_App.exception.ResourceNotFoundException;
import com.balu.Doctor_Booking_App.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(User user) {
        if(userRepository.existsByEmail(user.getEmail())) throw new ConflictException("Email already exists");

        return userRepository.save(user);
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User id not found"));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
