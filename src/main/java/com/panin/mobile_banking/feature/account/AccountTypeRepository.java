package com.panin.mobile_banking.feature.account;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.panin.mobile_banking.domain.AccountType;

@Repository
public interface AccountTypeRepository extends JpaRepository<AccountType,Integer> {

    Optional<AccountType> findByAlias(String alias);
    
}
