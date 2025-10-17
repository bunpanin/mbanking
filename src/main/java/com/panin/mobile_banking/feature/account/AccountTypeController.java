package com.panin.mobile_banking.feature.account;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.panin.mobile_banking.feature.account.dto.AccountTypeRespone;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/account-types")
@RequiredArgsConstructor
public class AccountTypeController {
    
    private final AccountTypeService accountTypeService;
    @PreAuthorize("hasAuthority('SCOPE_ROLE_USER')")
    @GetMapping
    List<AccountTypeRespone> getAll(){
        return accountTypeService.findAll();
    }
}