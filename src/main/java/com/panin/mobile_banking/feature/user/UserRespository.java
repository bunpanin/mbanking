package com.panin.mobile_banking.feature.user;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.panin.mobile_banking.domain.User;

@Repository
public interface UserRespository extends JpaRepository<User,Integer>{

    Optional<User> findByUuid(String uuid);
    
    // Select * from users where phone_number = ?
    Optional<User> findByPhoneNumber(String numberPhone);

    Optional<User> findByEmail(String email);

    //Derived Query Method
    Boolean existsByNationalCardId(String nationalCardId);

    // JPQL = Jakata Persistent Query Languge
    // @Query(value = "SELECT EXISTS (SELECT * FROM users WHERE national_id_card = ?1)", nativeQuery = true)  // raw sql query
    @Query("Select exists (select u from User as u where u.nationalCardId = ?1)") // JQPL
    Boolean isNationalIdCardExisted(String nationalCardId);
    Boolean existsByPhoneNumber(String phoneNumber);
    Boolean existsByEmail(String email);

    

}
