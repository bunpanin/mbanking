package com.panin.mobile_banking.mapper;

import java.util.List;

import org.mapstruct.Mapper;

import com.panin.mobile_banking.domain.CardType;
import com.panin.mobile_banking.feature.card.dto.CardTypeRespone;

@Mapper(componentModel = "spring")
public interface CardTypeMapper {
    List<CardTypeRespone> toAccountTypeListRespone(List<CardType> cardType);
}