package com.panin.mobile_banking.feature.auth;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.panin.mobile_banking.domain.EmailVerification;
import com.panin.mobile_banking.domain.User;

@Repository
public interface EmailVeriftcationRepository extends JpaRepository<EmailVerification,Integer>{
    Optional<EmailVerification> findByUser(User user);
}