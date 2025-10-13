package com.panin.mobile_banking.feature.card;
import java.util.List;
import com.panin.mobile_banking.feature.card.dto.CardTypeRespone;

public interface CardTypeService {

    List<CardTypeRespone> findAll();
    
}
