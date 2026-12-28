package com.cityvibe.dto;
import jakarta.validation.constraints.*;

public record RegisterRequest(@NotBlank String fullName,
        @NotBlank @Email String email,
        @Pattern(regexp = "\\d{10}") String phone,
        @NotBlank @Size(min = 8, max = 64) String password) {}