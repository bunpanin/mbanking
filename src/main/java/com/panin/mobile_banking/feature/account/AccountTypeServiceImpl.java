package com.panin.mobile_banking.feature.account;

import java.util.List;

import org.springframework.stereotype.Service;

import com.panin.mobile_banking.domain.AccountType;
import com.panin.mobile_banking.feature.account.dto.AccountTypeRespone;
import com.panin.mobile_banking.mapper.AccountTypeMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountTypeServiceImpl implements AccountTypeService{

    private final AccountTypeRepository accountTypeRepository;
    private final AccountTypeMapper accountTypeMapper;

    @Override
    public List<AccountTypeRespone> findAll(){
        List<AccountType> accountTypes = accountTypeRepository.findAll();
        return accountTypeMapper.toAccountTypeListRespone(accountTypes);
    }
    
}
