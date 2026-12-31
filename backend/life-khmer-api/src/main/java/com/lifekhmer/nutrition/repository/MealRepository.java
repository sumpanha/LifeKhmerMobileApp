package com.lifekhmer.nutrition.repository;

import com.lifekhmer.nutrition.entity.Meal;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

public interface MealRepository extends JpaRepository<Meal, UUID> {

    Optional<Meal> findByIdAndUserId(UUID id, UUID userId);

    @Query("select m from Meal m where m.user.id = :userId "
            + "and m.consumedAt >= :from and m.consumedAt < :to")
    Page<Meal> findByUserIdAndConsumedAtRange(
            @Param("userId") UUID userId,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to,
            Pageable pageable
    );
}
