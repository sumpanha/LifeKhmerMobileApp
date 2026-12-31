package com.lifekhmer.appointment.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotBlank(message = "Doctor name is required")
        @Size(max = 150)
        String doctorName,

        @NotBlank(message = "Healthcare facility is required")
        @Size(max = 200)
        String healthcareFacility,

        @NotNull(message = "Appointment time is required")
        LocalDateTime appointmentTime,

        @NotBlank(message = "Purpose is required")
        @Size(max = 255)
        String purpose,

        @Size(max = 30)
        @Pattern(
                regexp = "SCHEDULED|COMPLETED|CANCELLED",
                message = "Status must be SCHEDULED, COMPLETED, or CANCELLED"
        )
        String status,

        @Size(max = 1000)
        String notes,

        @Min(value = 0, message = "Reminder minutes must be between 0 and 10080")
        @Max(value = 10080, message = "Reminder minutes must be between 0 and 10080")
        Integer reminderMinutesBefore
) {}
