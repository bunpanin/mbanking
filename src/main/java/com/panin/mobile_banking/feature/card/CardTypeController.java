package com.panin.mobile_banking.feature.card;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.panin.mobile_banking.feature.card.dto.CardTypeRespone;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/card-types")
public class CardTypeController {

    private final CardTypeService cardTypeService;

    @PreAuthorize("hasRole('USER')")
    @GetMapping
    List<CardTypeRespone> findAll(){
        return cardTypeService.findAll();
    }
    
}
