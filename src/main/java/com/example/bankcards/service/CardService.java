package com.example.bankcards.service;

import com.example.bankcards.dto.CardActionRequestCreateDTO;
import com.example.bankcards.dto.CardActionRequestProcessDTO;
import com.example.bankcards.dto.CardBalanceDTO;
import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardDto;
import com.example.bankcards.dto.CardSearchCriteria;
import com.example.bankcards.dto.CardTransferRequestDTO;
import com.example.bankcards.entity.enumerate.CardStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface CardService {

    CardDto createCard(CardCreateRequest request);

    Page<CardDto> getAllCards(Pageable pageable);

    CardDto updateCardStatus(Long cardId, CardStatus status);

    CardDto blockCard(Long cardId);

    CardDto unblockCard(Long cardId);

    CardDto processRequest(Long requestId, CardActionRequestProcessDTO request);

    void deleteCard(Long cardId);

    Page<CardDto> getUserCards(Long userId, Pageable pageable);

    Page<CardDto> getUserCards(Long userId, CardSearchCriteria criteria, Pageable pageable);

    void createRequest(Long cardId, CardActionRequestCreateDTO blockRequestDTO);

    CardDto getCardDetails(Long cardId);

    BigDecimal getCardBalance(Long cardId);

    List<CardBalanceDTO> getUserCardBalances(Long userId);

    void transferBetweenCards(CardTransferRequestDTO request);
}