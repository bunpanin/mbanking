package com.panin.mobile_banking.feature.user;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.panin.mobile_banking.domain.Role;
import com.panin.mobile_banking.domain.User;
import com.panin.mobile_banking.feature.auth.RoleRepository;
import com.panin.mobile_banking.feature.user.dto.CreateUserRequest;
import com.panin.mobile_banking.feature.user.dto.UserImfoRespone;
import com.panin.mobile_banking.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRespository userRespository;
    private final UserMapper userMapper;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    // mail


    @Override
    public UserImfoRespone findByUuid(String uuid) {
        User user = userRespository.findByUuid(uuid)
            .orElseThrow(()-> 
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Uuid doen't exist !")      
        );
        return userMapper.toUserImforRespone(user);
    }

    @Override
    public void createNewUser(CreateUserRequest createUserRequest) {

        if(userRespository.isNationalIdCardExisted(createUserRequest.nationalCardId())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "National Card ID already exists !"
            );
        }

        if(userRespository.existsByPhoneNumber(createUserRequest.phoneNumber())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Phone Number already exists!"
            );
        }

        if(userRespository.existsByEmail(createUserRequest.email())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already exists!"
            );
        }

        if(!createUserRequest.password().equals(createUserRequest.comfirmedPassword())){
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Password do not match!"
            );
        }

        User user = userMapper.fromCreateUserRequest(createUserRequest);
        user.setUuid(UUID.randomUUID().toString());
        user.setIsAccountNonExpired(true);
        user.setIsAccountNonLocked(true);
        user.setIsCredentialsNonExpired(true);

        user.setIsVerified(false);
        user.setIsBlocked(false);
        user.setIsDeleted(false);
        user.setCreatedAt(LocalDateTime.now());
        user.setProfileImage("user-avartar.jpg");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // Add Role
        List<Role> roles = new ArrayList<>();
        roles.add(roleRepository.findById(1).get());
        roles.add(roleRepository.findById(5).orElseThrow());
        user.setRoles(roles);

        userRespository.save(user);





    }

    
}