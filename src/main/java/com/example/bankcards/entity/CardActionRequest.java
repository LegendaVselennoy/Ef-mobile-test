package com.example.bankcards.entity;

import com.example.bankcards.entity.enumerate.CardActionType;
import com.example.bankcards.entity.enumerate.RequestStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Entity
@Table(catalog = "test", schema = "banks_scheme", name = "card_action_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CardActionRequest {
    @Id
    private Long id;
    @ManyToOne
    @JoinColumn(name = "cards_id")
    private Card card;
    @Enumerated(EnumType.STRING)
    private CardActionType actionType;
    @Enumerated(EnumType.STRING)
    private RequestStatus status;
    private String userComment;
    private String adminComment;
    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;
}