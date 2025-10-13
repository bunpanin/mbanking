package com.panin.mobile_banking.mapper;

import org.mapstruct.Mapper;

import com.panin.mobile_banking.domain.User;
import com.panin.mobile_banking.feature.auth.dto.RegisterRequest;
import com.panin.mobile_banking.feature.user.dto.CreateUserRequest;
import com.panin.mobile_banking.feature.user.dto.UserImfoRespone;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserImfoRespone toUserImforRespone(User user);
    User fromCreateUserRequest(CreateUserRequest createUserRequest);
    User fromRegiserRequest(RegisterRequest registerRequest);
    
}
