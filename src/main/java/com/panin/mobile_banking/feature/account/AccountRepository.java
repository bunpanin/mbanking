package com.panin.mobile_banking.feature.account;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.panin.mobile_banking.domain.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account,Integer>{
    // define a logic
    Boolean existsByActNo(String actNo);
    Optional<Account> findByActNo(String actNo);
}
