package com.panin.mobile_banking.feature.user;
import com.panin.mobile_banking.feature.user.dto.CreateUserRequest;
import com.panin.mobile_banking.feature.user.dto.UserImfoRespone;

public interface UserService {
    UserImfoRespone findByUuid(String uuid);
    void createNewUser(CreateUserRequest createUserRequest);
    
}