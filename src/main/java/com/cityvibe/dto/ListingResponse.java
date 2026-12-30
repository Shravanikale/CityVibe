package com.cityvibe.dto;

import java.math.BigDecimal;
import com.cityvibe.entity.ListingType;

public record ListingResponse(Long id, String name, ListingType listingType, String description,
        String city, String address, BigDecimal latitude, BigDecimal longitude,
        BigDecimal price, Integer totalUnits) {}