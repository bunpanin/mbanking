package com.panin.mobile_banking.feature.account;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.panin.mobile_banking.feature.account.dto.AccountDetailRespone;
import com.panin.mobile_banking.feature.account.dto.CreateAccountRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void CreateNewAccount(@RequestBody CreateAccountRequest createAccountRequest){
        accountService.createNewAccount(createAccountRequest);
    }

    @GetMapping("/{actNo}")
    AccountDetailRespone findByActNo(@PathVariable String actNo){
        return accountService.findByActNo(actNo);
    }
    
}
