package com.example.bankcards.repository;

import com.example.bankcards.entity.Card;
import jakarta.annotation.Nullable;
import lombok.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CardRepository extends JpaRepository<Card, Long>, JpaSpecificationExecutor<Card> {
    Page<Card> findByUserId(Long userId, Pageable pageable);
    @NonNull
    @EntityGraph(attributePaths = {"user"})
    Page<Card> findAll(@Nullable Specification<Card> spec, @NonNull Pageable pageable);
    List<Card> findAllByUserId(Long userId);
}