package com.example.bankcards.controller;

import com.example.bankcards.dto.CardActionRequestProcessDTO;
import com.example.bankcards.dto.CardCreateRequest;
import com.example.bankcards.dto.CardDto;
import com.example.bankcards.entity.enumerate.CardStatus;
import com.example.bankcards.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/cards")
@RequiredArgsConstructor
@Tag(name = "Admin - Cards", description = "Admin management of bank cards")
public class AdminController {

    private final CardService cardService;

    @Operation(summary = "Create a new card")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Card created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error")
    })
    @PostMapping
    public ResponseEntity<CardDto> createCard(@RequestBody @Valid CardCreateRequest request) {
        CardDto cardDTO = cardService.createCard(request);
        return ResponseEntity.ok(cardDTO);
    }

    @Operation(summary = "Update card status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Card status updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid status")
    })
    @PutMapping("/{cardId}/status")
    public ResponseEntity<CardDto> updateCardStatus(
            @PathVariable Long cardId,
            @RequestParam String status) {
        CardStatus newStatus = CardStatus.valueOf(status);
        CardDto cardDTO = cardService.updateCardStatus(cardId, newStatus);
        return ResponseEntity.ok(cardDTO);
    }

    @Operation(summary = "Delete a card")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Card deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Card not found")
    })
    @DeleteMapping("/{cardId}")
    public ResponseEntity<String> deleteCard(@PathVariable Long cardId) {
        cardService.deleteCard(cardId);
        return ResponseEntity.ok("Card deleted successfully.");
    }

    @Operation(summary = "Get all cards with pagination")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of cards"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public Page<CardDto> getAllCards(
            @PageableDefault(sort = "id", direction = Sort.Direction.DESC) Pageable pageable) {
        return cardService.getAllCards(pageable);
    }

    @Operation(summary = "Process a card action request")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Request processed successfully"),
            @ApiResponse(responseCode = "404", description = "Request not found")
    })
    @PatchMapping("/{requestId}/process")
    public ResponseEntity<CardDto> processRequest(
            @PathVariable Long requestId,
            @RequestBody @Valid CardActionRequestProcessDTO requestDto) {
        CardDto cardDTO = cardService.processRequest(requestId, requestDto);
        return ResponseEntity.ok(cardDTO);
    }
}