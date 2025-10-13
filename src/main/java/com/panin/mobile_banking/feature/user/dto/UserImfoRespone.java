package com.panin.mobile_banking.feature.user.dto;

public record UserImfoRespone(
    String name,
    String gender,
    String phoneNumber,
    String email,
    String createdAt,
    String dob,
    String profileImage,
    String nationalCardId,
    String isDeleted
) {
    
}
