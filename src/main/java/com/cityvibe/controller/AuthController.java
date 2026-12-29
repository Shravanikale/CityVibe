
package com.cityvibe.controller;

import java.security.Principal;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.cityvibe.dto.LoginRequest;
import com.cityvibe.dto.RegisterRequest;
import com.cityvibe.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(
            @Valid @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public Map<String, String> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletRequest req,
            HttpServletResponse res) {

        return authService.login(request, req, res);
    }

    @GetMapping("/me")
    public Map<String, String> me(Principal principal) {

        return authService.getCurrentUser(principal);
    }
}
