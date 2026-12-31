package com.lifekhmer.common.validation;

import com.lifekhmer.appointment.dto.request.AppointmentRequest;
import com.lifekhmer.authentication.dto.request.RegisterRequest;
import com.lifekhmer.foodanalysis.dto.request.ConfirmFoodAnalysisRequest;
import com.lifekhmer.nutrition.dto.request.FoodRequest;
import com.lifekhmer.nutrition.entity.MealType;
import com.lifekhmer.symptoms.dto.request.SymptomRecordRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

class RequestValidationTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    @Test
    void registerRejectsFutureDateOfBirth() {
        RegisterRequest request = new RegisterRequest(
                "Sokha Test",
                "sokha@example.com",
                "password123",
                LocalDate.now().plusDays(1)
        );

        assertThat(fieldsWithViolations(request)).contains("dateOfBirth");
    }

    @Test
    void symptomRecordRejectsFutureRecordedAt() {
        SymptomRecordRequest request = new SymptomRecordRequest(
                "Headache",
                3,
                null,
                LocalDateTime.now().plusMinutes(5)
        );

        assertThat(fieldsWithViolations(request)).contains("recordedAt");
    }

    @Test
    void appointmentRejectsInvalidStatusAndReminderBounds() {
        AppointmentRequest request = new AppointmentRequest(
                "Dr. Chan",
                "Clinic",
                LocalDateTime.now().plusDays(1),
                "Checkup",
                "UNKNOWN",
                null,
                10081
        );

        assertThat(fieldsWithViolations(request)).contains("status", "reminderMinutesBefore");
    }

    @Test
    void foodRequestRejectsExcessiveNutrientValues() {
        FoodRequest request = new FoodRequest(
                "Test Food",
                null,
                BigDecimal.valueOf(1001),
                BigDecimal.valueOf(101),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        assertThat(fieldsWithViolations(request)).contains("caloriesPer100g", "proteinPer100g");
    }

    @Test
    void confirmFoodAnalysisRejectsFutureTimeAndOversizedPortion() {
        ConfirmFoodAnalysisRequest request = new ConfirmFoodAnalysisRequest(
                MealType.LUNCH,
                "Test Food",
                BigDecimal.valueOf(5001),
                LocalDateTime.now().plusMinutes(5),
                null
        );

        assertThat(fieldsWithViolations(request))
                .contains("portionGrams", "consumedAt");
    }

    private Set<String> fieldsWithViolations(Object request) {
        return validator.validate(request).stream()
                .map(ConstraintViolation::getPropertyPath)
                .map(Object::toString)
                .collect(Collectors.toSet());
    }
}
