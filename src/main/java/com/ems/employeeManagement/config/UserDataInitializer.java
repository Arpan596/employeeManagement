package com.ems.employeeManagement.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ems.employeeManagement.entity.AppUser;
import com.ems.employeeManagement.entity.UserRole;
import com.ems.employeeManagement.repository.AppUserRepository;

@Configuration
public class UserDataInitializer {

    @Bean
    public CommandLineRunner initializeUsers(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            if (appUserRepository.findByUsername("admin").isEmpty()) {
                appUserRepository.save(AppUser.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin123"))
                        .role(UserRole.ADMIN)
                        .build());
            }

            if (appUserRepository.findByUsername("employee").isEmpty()) {
                appUserRepository.save(AppUser.builder()
                        .username("employee")
                        .password(passwordEncoder.encode("employee123"))
                        .role(UserRole.USER)
                        .build());
            }
        };
    }
}
