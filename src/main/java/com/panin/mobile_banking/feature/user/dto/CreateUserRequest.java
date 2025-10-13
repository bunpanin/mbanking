package com.panin.mobile_banking.feature.user.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateUserRequest(
    @NotBlank(message = "Name is required!")
    @Size(max = 100, message = "Name must be less than 100 charaters")
    String name,
    @NotBlank(message = "PhoneNumber is required!")
    String phoneNumber,
    @NotBlank(message = "NationalCardID is required!")
    String nationalCardId,
    @NotBlank(message = "Email is required!")
    String email,
    @NotBlank(message = "Pin is required!")
    String pin,
    @NotNull(message = "DateOfBirth is required!")
    LocalDate dob,
    @NotBlank(message = "ProfileImage is required!")
    String profileImage,
    @NotBlank(message = "Gender is required!")
    String gender,
    @NotBlank(message = "Password is required!")
    String password,
    @NotBlank(message = "ComfirmedPassword is required!")
    String comfirmedPassword
){
    
}
