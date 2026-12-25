package com.ems.employeeManagement.auth;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.employeeManagement.dto.LoginRequest;
import com.ems.employeeManagement.dto.LoginResponse;
import com.ems.employeeManagement.entity.AppUser;
import com.ems.employeeManagement.repository.AppUserRepository;
import com.ems.employeeManagement.security.JwtService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        AppUser appUser = appUserRepository.findByUsername(request.username())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), appUser.getPassword())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        String role = appUser.getRole().name();
        String token = jwtService.generateToken(appUser.getUsername(), role);

        return new LoginResponse(token, appUser.getUsername(), role);
    }
}
