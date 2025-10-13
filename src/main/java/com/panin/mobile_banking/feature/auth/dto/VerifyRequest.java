package com.panin.mobile_banking.feature.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record VerifyRequest(
    @NotBlank
    String email,
    @NotBlank
    String verificationCode
) {
    
}
