package com.lifekhmer.nutrition.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record FoodRequest(
        @NotBlank
        @Size(max = 150)
        String name,

        @Size(max = 150)
        String nameKm,

        @NotNull
        @DecimalMin("0")
        @DecimalMax("1000")
        BigDecimal caloriesPer100g,

        @NotNull
        @DecimalMin("0")
        @DecimalMax("100")
        BigDecimal proteinPer100g,

        @NotNull
        @DecimalMin("0")
        @DecimalMax("100")
        BigDecimal carbohydratesPer100g,

        @NotNull
        @DecimalMin("0")
        @DecimalMax("100")
        BigDecimal fatPer100g,

        @NotNull
        @DecimalMin("0")
        @DecimalMax("100")
        BigDecimal sugarPer100g,

        @NotNull
        @DecimalMin("0")
        @DecimalMax("100")
        BigDecimal fiberPer100g
) {
}