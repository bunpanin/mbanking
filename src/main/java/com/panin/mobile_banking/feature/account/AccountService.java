package com.panin.mobile_banking.feature.account;
import com.panin.mobile_banking.feature.account.dto.AccountDetailRespone;
import com.panin.mobile_banking.feature.account.dto.CreateAccountRequest;

public interface AccountService {
    
    AccountDetailRespone findByActNo(String actNo);
    void createNewAccount(CreateAccountRequest createAccountRequest);   
}