package com.lifekhmer.foodanalysis.dto.request;

import com.lifekhmer.nutrition.entity.MealType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ConfirmFoodAnalysisRequest(
        @NotNull(message = "Meal type is required")
        MealType mealType,

        @Size(max = 150)
        String customFoodName,

        @NotNull(message = "Portion in grams is required")
        @Positive(message = "Portion must be greater than zero")
        @DecimalMax(value = "5000", message = "Portion must not exceed 5000 grams")
        BigDecimal portionGrams,

        @PastOrPresent(message = "Consumed time cannot be in the future")
        LocalDateTime consumedAt,

        @Size(max = 1000)
        String notes
) {}
