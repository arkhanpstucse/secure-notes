package com.notes.controller;

import com.notes.dto.RegisterRequest;
import com.notes.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Register a new USER.
     * POST /api/auth/register/user
     */
    @PostMapping("/register/user")
    @ResponseStatus(HttpStatus.CREATED)
    public String registerUser(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, "ROLE_USER");
    }

    /**
     * Register a new ADMIN.
     * POST /api/auth/register/admin
     */
    @PostMapping("/register/admin")
    @ResponseStatus(HttpStatus.CREATED)
    public String registerAdmin(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, "ROLE_ADMIN");
    }
}
