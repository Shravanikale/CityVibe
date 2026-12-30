package com.cityvibe.dto;

import java.math.BigDecimal;
import com.cityvibe.entity.ListingType;
import jakarta.validation.constraints.*;

public record ListingRequest(@NotNull Long cityId, @NotNull ListingType listingType,
        @NotBlank String name, String description, String address,
        @NotNull @DecimalMin("-90") @DecimalMax("90") BigDecimal latitude,
        @NotNull @DecimalMin("-180") @DecimalMax("180") BigDecimal longitude,
        @PositiveOrZero BigDecimal price, @PositiveOrZero Integer totalUnits) {}