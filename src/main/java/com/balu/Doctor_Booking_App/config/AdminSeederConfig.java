package com.balu.Doctor_Booking_App.config;

import com.balu.Doctor_Booking_App.enums.Role;
import com.balu.Doctor_Booking_App.repository.UserRepository;
import com.balu.Doctor_Booking_App.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdminSeederConfig {
    private static final Logger log = LoggerFactory.getLogger(AdminSeederConfig.class);

    @Bean
    public ApplicationRunner seedAdmin(
            UserRepository repository,
            UserService service,
            @Value("${ADMIN_EMAIL:}") String adminEmail,
            @Value("${ADMIN_PASSWORD:}") String adminPassword) {
        return args -> {
            if (adminEmail.isBlank() || adminPassword.isBlank()) {
                log.info("ADMIN_EMAIL or ADMIN_PASSWORD is not set; skipping admin seeding");
                return;
            }

            if (repository.existsByRole(Role.ROLE_ADMIN)) {
                log.info("Admin user already exists; skipping admin seeding");
                return;
            }

            service.createAdmin(adminEmail, adminPassword);
            log.info("Initial admin user seeded for email: {}", adminEmail);
        };
    }
}
