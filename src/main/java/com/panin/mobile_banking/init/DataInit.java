package com.panin.mobile_banking.init;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.panin.mobile_banking.domain.AccountType;
import com.panin.mobile_banking.domain.CardType;
import com.panin.mobile_banking.domain.Role;
import com.panin.mobile_banking.domain.User;
import com.panin.mobile_banking.feature.account.AccountTypeRepository;
import com.panin.mobile_banking.feature.auth.RoleRepository;
import com.panin.mobile_banking.feature.card.CardTypeRepository;
import com.panin.mobile_banking.feature.user.UserRespository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInit {

    private final CardTypeRepository cardTypeRepository;
    private final AccountTypeRepository accountTypeRepository;
    private final UserRespository userRespository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @PostConstruct
    void init(){
        initCardTypeData();
        initAccountTypeData();
        initRoleData();
        initUserData();
    
    }

    private void initRoleData(){
        List<Role> roles = new ArrayList<>();
        roles.add(Role.builder().name("USER").build());
        roles.add(Role.builder().name("CUSTOMER").build());
        roles.add(Role.builder().name("STAFF").build());
        roles.add(Role.builder().name("MANAGER").build());
        roles.add(Role.builder().name("ADMIN").build());
        
        roleRepository.saveAll(roles);
    }

    private void initUserData(){
        User user1 = new User();
            user1.setUuid(UUID.randomUUID().toString());
            user1.setEmail("bunpanin017@gmail.com");
            user1.setPhoneNumber("066260411");
            user1.setPassword(passwordEncoder.encode("pwd"));
            user1.setPin("123");
            user1.setProfileImage("panin.jpg");
            user1.setNationalCardId("123456789");
            user1.setGender("Male");
            user1.setName("Panin");
            user1.setCreatedAt(LocalDateTime.now());
            user1.setDob(LocalDate.of(2005, 11, 14));

            user1.setIsBlocked(false);
            user1.setIsVerified(true );
            user1.setIsDeleted(false);
            user1.setIsAccountNonExpired(true);
            user1.setIsAccountNonLocked(true);
            user1.setIsCredentialsNonExpired(true);

            List<Role> roles = new ArrayList<>();
            // roles.add(roleRepository.findById(1).get());
            roles.add(roleRepository.findById(1).get());
            roles.add(roleRepository.findById(2).orElseThrow());
            roles.add(roleRepository.findById(3).orElseThrow());
            roles.add(roleRepository.findById(4).orElseThrow());
            roles.add(roleRepository.findById(5).orElseThrow());
            user1.setRoles(roles);

            // save to database
            userRespository.save(user1);

    }

    private void initCardTypeData(){
        CardType visa = new CardType();
            visa.setName("Visa");
            visa.setAlias("visa");
            visa.setIsDeleted(false);
        CardType masterCard = new CardType();
            masterCard.setName("MasterCard");
            masterCard.setAlias("mastercard");
            masterCard.setIsDeleted(false);
        // cardTypeRepository.save(visa);
        // cardTypeRepository.save(masterCard);
        cardTypeRepository.saveAll(
            List.of(visa,masterCard)
        );
    }

    private void initAccountTypeData(){
        AccountType saving = new AccountType();
            saving.setName("Saving Account");
            saving.setAlias("saving-account");
            saving.setDescription("This my saving account!");
            saving.setIsDeleted(false);
        AccountType payroll = new AccountType();
            payroll.setName("Payroll Account");
            payroll.setAlias("payroll-account");
            payroll.setDescription("This my payroll account!");
            payroll.setIsDeleted(false);
        AccountType current = new AccountType();
            current.setName("Current Account");
            current.setAlias("current-account");
            current.setDescription("This my current account!");            
            current.setIsDeleted(true);
        accountTypeRepository.saveAll(
            List.of(saving,payroll,current)
        );
    }

    
}
