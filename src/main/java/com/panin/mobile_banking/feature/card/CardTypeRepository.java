package com.panin.mobile_banking.feature.card;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.panin.mobile_banking.domain.CardType;

@Repository
public interface CardTypeRepository  extends JpaRepository<CardType,Integer>{
    

}
