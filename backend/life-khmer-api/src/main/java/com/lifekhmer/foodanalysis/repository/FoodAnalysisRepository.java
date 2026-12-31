package com.lifekhmer.foodanalysis.repository;

import com.lifekhmer.foodanalysis.entity.FoodAnalysis;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FoodAnalysisRepository extends JpaRepository<FoodAnalysis, UUID> {
    Page<FoodAnalysis> findByUserId(UUID userId, Pageable pageable);
    Optional<FoodAnalysis> findByIdAndUserId(UUID id, UUID userId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from FoodAnalysis a where a.id = :id and a.user.id = :userId")
    Optional<FoodAnalysis> findByIdAndUserIdForUpdate(
            @Param("id") UUID id,
            @Param("userId") UUID userId
    );
}
