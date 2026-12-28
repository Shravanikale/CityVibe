package com.cityvibe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.cityvibe.entity.TransportType;
import jakarta.validation.constraints.*;

public record TransportRequest(@NotNull TransportType transportType, @NotBlank String operatorName,
        @NotNull Long fromCityId, Long toCityId,
        @DecimalMin("-90") @DecimalMax("90") BigDecimal pickupLatitude,
        @DecimalMin("-180") @DecimalMax("180") BigDecimal pickupLongitude,
        @Future LocalDateTime departureTime, @Future LocalDateTime arrivalTime,
        @NotNull @PositiveOrZero BigDecimal price, @Positive int totalSeats) {}