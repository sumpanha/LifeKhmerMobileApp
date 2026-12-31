package com.lifekhmer.nutrition.repository;

import com.lifekhmer.nutrition.entity.Food;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface FoodRepository extends JpaRepository<Food, UUID> {

    boolean existsByNormalizedName(String normalizedName);

    Optional<Food> findByNormalizedName(String normalizedName);

    Page<Food> findByNormalizedNameContainingOrNameKmContainingIgnoreCase(
            String normalizedName,
            String nameKm,
            Pageable pageable);
}
