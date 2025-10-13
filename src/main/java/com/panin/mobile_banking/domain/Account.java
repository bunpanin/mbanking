package com.panin.mobile_banking.domain;
import java.math.BigDecimal;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "accounts")
public class Account{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(length = 50)
    private String aliasName;
    @Column(unique = true , length = 9 , nullable = false)
    private String actNo;
    @Column(nullable = false)
    private BigDecimal balance;
    @Column(nullable = false)
    private Boolean isHidden;
    @Column(nullable = false)
    private BigDecimal transferLimit;
    @Column(nullable = false)
    private Boolean isDeleted;
    @Column(nullable = false , length = 50)
    private String phoneNumber;

    @ManyToOne
    private AccountType accountType;

    @OneToOne
    private Card card;

    @OneToMany(mappedBy = "account")
    private List<UserAccount> UserAccounts;

    @OneToMany(mappedBy = "owner")
    private List<Transaction> transactionOfOwner;
}
