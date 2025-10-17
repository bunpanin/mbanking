package com.panin.mobile_banking.feature.auth;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.panin.mobile_banking.feature.auth.dto.JwtResponse;
import com.panin.mobile_banking.feature.auth.dto.LoginRequest;
import com.panin.mobile_banking.feature.auth.dto.RefreshTokenRequest;
import com.panin.mobile_banking.feature.auth.dto.RegisterRequest;
import com.panin.mobile_banking.feature.auth.dto.VerifyRequest;

import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

     @PostMapping("/refresh")
    JwtResponse refreshToken(@Valid @RequestBody RefreshTokenRequest refreshTokenRequest) {
        return authService.refreshToken(refreshTokenRequest);
    }


    @PostMapping("/login")
    JwtResponse login(@RequestBody @Valid LoginRequest loginRequest) {
        return authService.login(loginRequest);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    void register(@Valid @RequestBody RegisterRequest registerRequest) throws MessagingException{
        authService.register(registerRequest);
    }

    @PostMapping("/verify")
    @ResponseStatus(HttpStatus.OK)
    void verify(@Valid @RequestBody VerifyRequest verifyRequest){
        authService.verify(verifyRequest);
    }
       
}
