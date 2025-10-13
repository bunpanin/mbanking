package com.panin.mobile_banking.domain;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @ManyToOne
    private Account owner;
    @ManyToOne
    private Account receiver;
    private String paymentReceiver; // StudentCardId , BillNo , PhoneNumber
    @Column(columnDefinition = "TEXT")
    private String remark;
    @Column(nullable = false)
    private BigDecimal amount;
    @Column(nullable = false, length = 30)
    private String transitionType;
    @Column(nullable = false)
    private LocalDateTime transactionAt;
    @Column(nullable = false)
    private Boolean status;
    @Column(nullable = false)
    private Boolean isDeleted;
        
}
