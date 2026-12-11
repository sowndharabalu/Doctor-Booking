package com.balu.Doctor_Booking_App.security;

import com.balu.Doctor_Booking_App.entity.User;
import com.balu.Doctor_Booking_App.repository.UserRepository;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class CurrentUserService {
    private final UserRepository repository;

    public CurrentUserService(UserRepository repository) {
        this.repository = repository;
    }

    public String getCurrentEmail() {
        Authentication authentication = getAuthentication();

        if (authentication == null) return null;

        return authentication.getName();
    }

    public User getCurrentUser() {
        String email = getCurrentEmail();

        if (email == null) {
            return null;
        }

        return repository.findByEmail(email)
                .orElseThrow(() -> new InsufficientAuthenticationException("Authenticated user not found"));
    }

    public boolean isDoctor() {
        Authentication authentication = getAuthentication();

        if (authentication == null) return false;

        return authentication.getAuthorities().stream()
                .anyMatch(
                        authority -> authority.getAuthority().equals("ROLE_DOCTOR")
                );
    }

    public boolean isAdmin() {
        Authentication authentication = getAuthentication();

        if (authentication == null) return false;

        return authentication.getAuthorities().stream()
                .anyMatch(
                        authority -> authority.getAuthority().equals("ROLE_ADMIN")
                );
    }

    private Authentication getAuthentication() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || authentication instanceof AnonymousAuthenticationToken) {
            return null;
        }

        return authentication;
    }
}
