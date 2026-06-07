package com.tbs.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.tbs.entities.User;
import com.tbs.enums.Role;
import com.tbs.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (!userRepo.existsByEmail("admin@gmail.com")) {

            User admin = new User();

            admin.setFullName("System Admin");
            admin.setEmail("admin@gmail.com");
            admin.setMobile("9999999999");

            admin.setPassword(
                    passwordEncoder.encode("admin123"));

            admin.setUserRole(Role.ADMIN);

            userRepo.save(admin);

            System.out.println(
                    "Admin user created successfully.");
        }
    }
}