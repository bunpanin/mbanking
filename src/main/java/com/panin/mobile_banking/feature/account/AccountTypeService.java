package com.panin.mobile_banking.feature.account;
import java.util.List;
import com.panin.mobile_banking.feature.account.dto.AccountTypeRespone;

public interface AccountTypeService {

    List<AccountTypeRespone> findAll();

}
