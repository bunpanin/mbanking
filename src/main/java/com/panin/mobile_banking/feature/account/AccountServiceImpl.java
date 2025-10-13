package com.panin.mobile_banking.feature.account;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.panin.mobile_banking.domain.Account;
import com.panin.mobile_banking.domain.AccountType;
import com.panin.mobile_banking.domain.User;
import com.panin.mobile_banking.domain.UserAccount;
import com.panin.mobile_banking.feature.account.dto.AccountDetailRespone;
import com.panin.mobile_banking.feature.account.dto.CreateAccountRequest;
import com.panin.mobile_banking.feature.user.UserRespository;
import com.panin.mobile_banking.mapper.AccountMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final UserAccountRepository userAccountRepository;
    private final UserRespository userRespository;
    private final AccountMapper accountMapper;
    private final AccountTypeRepository accountTypeRepository;
    private final AccountRepository accountRepository;

    @Override
    public void createNewAccount(CreateAccountRequest createAccountRequest) {
    
        // AccountType accountType = accountTypeRepository.findByAlias(null)
        AccountType accountType = accountTypeRepository.findByAlias(createAccountRequest.accountTypeAlias()).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Account Type Not Found !"
            )
        );

        if(accountRepository.existsByActNo(createAccountRequest.actNo())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Your Account-No Already Exitst!"
            );

        }
        System.out.println("Work Here");
        User user = userRespository.findByPhoneNumber(createAccountRequest.phoneNumber())
            .orElseThrow(()-> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Phone Number doesn't exist!"
                )
            );   

        Account account  = accountMapper.fromCreateAccountRequest(createAccountRequest);
        account.setTransferLimit(BigDecimal.valueOf(5000.0));
        account.setAliasName("");
        account.setAccountType(accountType);
        account.setIsHidden(false);
        account.setIsDeleted(false);
        // accountRepository.save(account);
        
        UserAccount userAccount = new UserAccount();
        userAccount.setUser(user);
        userAccount.setAccount(account);
        userAccount.setCreatedAt(LocalDateTime.now());
        userAccount.setIsDeleted(false);
        userAccount.setIsBlocked(false);

        userAccountRepository.save(userAccount);
        // accountRepository.save(account); 


    }

    @Override
    public AccountDetailRespone findByActNo(String actNo) {
        
        Account account = accountRepository.findByActNo(actNo)
            .orElseThrow(()->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Account does't exist"
                )
            );
        return accountMapper.toAccountDetailRespone(account);
    }
    
}
