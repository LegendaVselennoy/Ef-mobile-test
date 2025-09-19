package com.example.bankcards.dto;

import com.example.bankcards.entity.enumerate.CardStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardDto {
    private Long id;
    private String numberMasked;
    private String holderName;
    private String formattedExpiryDate;
    private CardStatus status;
    private BigDecimal balance;
}