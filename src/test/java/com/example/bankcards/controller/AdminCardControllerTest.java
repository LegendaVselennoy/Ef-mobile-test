package com.example.bankcards.controller;

import com.example.bankcards.dto.CardActionRequestProcessDTO;
import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardDto;
import com.example.bankcards.entity.enumerate.CardStatus;
import com.example.bankcards.service.CardService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpServerErrorException;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class AdminCardControllerTest {
    @Mock
    private CardService cardService;

    @InjectMocks
    private AdminController adminCardController;

    private CardDto mockCardDTO;
    private CardCreateRequest mockCreateRequest;
    private CardActionRequestProcessDTO mockProcessDTO;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        mockCardDTO = CardDto.builder()
                .id(1L)
                .numberMasked("**** **** **** 1234")
                .holderName("JOHN DOE")
                .formattedExpiryDate("12/26")
                .status(CardStatus.ACTIVE)
                .balance(new BigDecimal("100.00"))
                .build();

        mockCreateRequest = new CardCreateRequest(
                "encryptedDataExampleEncryptedDataExampleEncryptedDataExample1234",
                "1234",
                "JOHN DOE",
                LocalDate.now().plusYears(1),
                10L
        );

        mockProcessDTO = new CardActionRequestProcessDTO(true, "Approved after review.");
    }


    @Test
    public void testCreateCard() {
        when(cardService.createCard(any(CardCreateRequest.class))).thenReturn(mockCardDTO);

        ResponseEntity<CardDto> response = adminCardController.createCard(mockCreateRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockCardDTO, response.getBody());
        verify(cardService, times(1)).createCard(any(CardCreateRequest.class));
    }

    @Test
    public void testUpdateCardStatus() {
        when(cardService.updateCardStatus(eq(1L), any(CardStatus.class))).thenReturn(mockCardDTO);

        ResponseEntity<CardDto> response = adminCardController.updateCardStatus(1L, "ACTIVE");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockCardDTO, response.getBody());
        verify(cardService, times(1)).updateCardStatus(eq(1L), any(CardStatus.class));
    }

    @Test
    public void testDeleteCard() {
        doNothing().when(cardService).deleteCard(1L);

        ResponseEntity<String> response = adminCardController.deleteCard(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Card deleted successfully.", response.getBody());
        verify(cardService, times(1)).deleteCard(1L);
    }

    @Test
    public void testGetAllCards() {
        Pageable pageable = PageRequest.of(0, 10, Sort.by("id").descending());

        @SuppressWarnings("unchecked")
        Page<CardDto> mockPage = (Page<CardDto>) mock(Page.class);
        when(cardService.getAllCards(pageable)).thenReturn(mockPage);

        Page<CardDto> response = adminCardController.getAllCards(pageable);

        assertNotNull(response);
        verify(cardService, times(1)).getAllCards(pageable);
    }


    @Test
    public void testProcessRequest() {
        when(cardService.processRequest(eq(1L), any(CardActionRequestProcessDTO.class))).thenReturn(mockCardDTO);

        ResponseEntity<CardDto> response = adminCardController.processRequest(1L, mockProcessDTO);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockCardDTO, response.getBody());
        verify(cardService, times(1)).processRequest(eq(1L), any(CardActionRequestProcessDTO.class));
    }

    @Test
    public void testProcessRequestThrowsException() {
        when(cardService.processRequest(eq(1L), any(CardActionRequestProcessDTO.class)))
                .thenThrow(new HttpServerErrorException(HttpStatus.INTERNAL_SERVER_ERROR, "Error processing request"));

        assertThrows(HttpServerErrorException.class, () -> {
            adminCardController.processRequest(1L, mockProcessDTO);
        });

        verify(cardService, times(1)).processRequest(eq(1L), any(CardActionRequestProcessDTO.class));
    }
}