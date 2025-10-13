package com.panin.mobile_banking.security;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.panin.mobile_banking.domain.User;
import com.panin.mobile_banking.feature.user.UserRespository;
import lombok.RequiredArgsConstructor;

// this is second step 2.

@Service
@RequiredArgsConstructor
public class UserDetailServiceImpl implements UserDetailsService{

    private final UserRespository userRespository;

    @Override
    // username is we submited
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println(username);

        User user = userRespository.findByEmail(username)
            .orElseThrow(() -> new UsernameNotFoundException(username));
        // payload
        CustomUserDetail customUserDetail = new CustomUserDetail();
        customUserDetail.setUser(user);
        return customUserDetail;
    }
}
