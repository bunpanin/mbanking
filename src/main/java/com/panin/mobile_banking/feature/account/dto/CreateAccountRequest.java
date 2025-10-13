package com.panin.mobile_banking.feature.account.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
public record CreateAccountRequest(
    @NotBlank(message = "Account-No is required!")
    @Size(message = "Account-No must be 9 digite", min = 9, max = 9)
    String actNo,
    @NotBlank(message = "Account Type is required!")
    String accountTypeAlias,
    @Positive(message = "Balance must be greater then 0")
    @NotNull(message = "First balance must be 5 up")
    BigDecimal balance,
    @NotBlank(message =  "Phone Number is required !") 
    String phoneNumber
) {
    
}
