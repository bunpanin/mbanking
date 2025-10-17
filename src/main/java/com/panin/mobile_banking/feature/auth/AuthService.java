package com.panin.mobile_banking.feature.auth;

import com.panin.mobile_banking.feature.auth.dto.JwtResponse;
import com.panin.mobile_banking.feature.auth.dto.LoginRequest;
import com.panin.mobile_banking.feature.auth.dto.RefreshTokenRequest;
import com.panin.mobile_banking.feature.auth.dto.RegisterRequest;
import com.panin.mobile_banking.feature.auth.dto.VerifyRequest;

import jakarta.mail.MessagingException;

public interface AuthService {
    
    JwtResponse refreshToken(RefreshTokenRequest refreshTokenRequest);

    JwtResponse login(LoginRequest loginRequest);

    void register(RegisterRequest registerRequest) throws MessagingException;

    void verify(VerifyRequest verifyRequest);
}
