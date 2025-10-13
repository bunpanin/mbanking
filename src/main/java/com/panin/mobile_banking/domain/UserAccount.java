package com.panin.mobile_banking.domain;

import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "user_accounts")
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private Boolean isBlocked;
    @Column(nullable = false)
    private Boolean isDeleted;
    private LocalDateTime createdAt;

    @ManyToOne
    private User user;
    
    @JoinColumn(unique = true)
    @ManyToOne(cascade = CascadeType.PERSIST) // propagate save account
    private Account account;
}
