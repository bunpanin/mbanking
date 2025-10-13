package com.panin.mobile_banking.feature.auth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.panin.mobile_banking.domain.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role,Integer>{

}
