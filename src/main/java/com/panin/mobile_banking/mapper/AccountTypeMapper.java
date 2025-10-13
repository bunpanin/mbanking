package com.panin.mobile_banking.mapper;
import java.util.List;
import org.mapstruct.Mapper;
import com.panin.mobile_banking.domain.AccountType;
import com.panin.mobile_banking.feature.account.dto.AccountTypeRespone;

@Mapper(componentModel = "spring")
public interface AccountTypeMapper {
    List<AccountTypeRespone> toAccountTypeListRespone(List<AccountType> accountType);
    
}
