package com.example.studentapi.dto;

import jakarta.validation.constraints.*;

public record StudentRequest(
        @NotBlank String npm,
        @NotBlank String name,
        @DecimalMin("0.0") @DecimalMax("4.0") Double gpa
) {}
