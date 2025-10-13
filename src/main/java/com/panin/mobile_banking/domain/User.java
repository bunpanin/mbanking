package com.panin.mobile_banking.domain;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor

@Entity
@Table(name = "users")
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, unique = true)
    private String uuid;
    @Column(nullable = false , length = 6)
    private String pin;
    @Column(nullable = false , unique = true , length = 50)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false , unique = true , length = 50)
    private String nationalCardId;
    @Column(nullable =  false , length = 100)
    private String name;
    @Column(nullable = false)
    private LocalDate dob;
    @Column(nullable = false)
    private String gender;
    private String profileImage;
    @Column(nullable = false , length = 50)
    private String phoneNumber;
    @Column(unique = true , length = 50)
    private String studentCardId;
    // optional field
    private String position;
    private String companyName;
    private String employeeType;
    private String cityOrProvince;
    private String khanOrDistrict;
    private String sangkatOrCommune;
    private String street;
    private String village;
    private BigDecimal monthlyIcomeRange;
    private String mainSourceOfIcome;

    private LocalDateTime createdAt;
    private Boolean isVerified;
    private Boolean isBlocked;

    // security
    private Boolean isAccountNonExpired;
    private Boolean isAccountNonLocked;
    private Boolean isCredentialsNonExpired;
    private Boolean isDeleted;

    @OneToMany(mappedBy = "user")
    private List<UserAccount> UserAccounts;

    // @ManyToMany() 
    @ManyToMany(fetch = FetchType.EAGER) // EAGET  LAZY
    @JoinTable(joinColumns = @JoinColumn(name =  "user_id", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "role_id" , referencedColumnName = "id")
    )
    private List<Role> roles;    
}
