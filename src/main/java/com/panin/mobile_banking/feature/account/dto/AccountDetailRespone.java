package com.panin.mobile_banking.feature.account.dto;

import java.math.BigDecimal;

public record AccountDetailRespone(
    String aliasName,
    String actNo,
    BigDecimal balance,
    BigDecimal transferLimit,
    Boolean isHidden
) {
    
}
