package com.panin.mobile_banking.security;
import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import com.panin.mobile_banking.domain.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// this is first step 1.
@Getter
@Setter
@NoArgsConstructor


// Customize 
public class CustomUserDetail implements UserDetails{
    // your data
    private User user;
    
    // this function return authorities or permission
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return user.getRoles();
    }
    // this function return password
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    // this function return username
    @Override
    public String getUsername() {
        return user.getEmail();
    }

    @Override
    public boolean isAccountNonExpired(){
        return user.getIsAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked(){
        return user.getIsAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired(){
        return user.getIsCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled(){
        return !user.getIsDeleted();
    }   
}
