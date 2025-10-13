package com.panin.mobile_banking.feature.card;

import java.util.List;

import org.springframework.stereotype.Service;
import com.panin.mobile_banking.domain.CardType;
import com.panin.mobile_banking.feature.card.dto.CardTypeRespone;
import com.panin.mobile_banking.mapper.CardTypeMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CardTypeServiceImpl implements CardTypeService{

    private final CardTypeRepository cardTypeRepository;
    private final CardTypeMapper cardTypeMapper;

    @Override
    public List<CardTypeRespone> findAll() {
        List<CardType> cardTypes = cardTypeRepository.findAll();
        return cardTypeMapper.toAccountTypeListRespone(cardTypes);
    }
    
}
