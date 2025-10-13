package com.panin.mobile_banking.mapper;

import org.mapstruct.Mapper;

import com.panin.mobile_banking.domain.Account;
import com.panin.mobile_banking.feature.account.dto.AccountDetailRespone;
import com.panin.mobile_banking.feature.account.dto.CreateAccountRequest;

@Mapper(componentModel = "spring")
public interface AccountMapper{
    // Account fromCreateAccountRequest(CreateAccountRequest createAccountRequest);
    Account fromCreateAccountRequest(CreateAccountRequest createAccountRequest);
    AccountDetailRespone toAccountDetailRespone(Account account);
   
}