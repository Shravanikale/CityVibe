package com.cityvibe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.cityvibe.entity.Category;
import jakarta.validation.constraints.*;

public record EventRequest(@NotNull Long cityId, @NotBlank String title,
        @NotNull Category category, String description, String venueName, String address,
        @NotNull @DecimalMin("-90") @DecimalMax("90") BigDecimal latitude,
        @NotNull @DecimalMin("-180") @DecimalMax("180") BigDecimal longitude,
        @NotNull @Future LocalDateTime startTime,
        @NotNull @Future LocalDateTime endTime,
        @NotNull @PositiveOrZero BigDecimal ticketPrice,
        @Positive int totalSeats) {}