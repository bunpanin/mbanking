package com.panin.mobile_banking.feature.auth;

import com.panin.mobile_banking.feature.auth.dto.RegisterRequest;
import com.panin.mobile_banking.feature.auth.dto.VerifyRequest;

import jakarta.mail.MessagingException;

public interface AuthService {
    void register(RegisterRequest registerRequest) throws MessagingException;
    void verify(VerifyRequest verifyRequest);
}
