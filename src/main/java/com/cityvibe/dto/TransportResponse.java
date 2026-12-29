package com.cityvibe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.cityvibe.entity.TransportType;

public record TransportResponse(Long id, TransportType transportType, String operatorName,
        String fromCity, String toCity, BigDecimal pickupLatitude, BigDecimal pickupLongitude,
        LocalDateTime departureTime, LocalDateTime arrivalTime,
        BigDecimal price, int availableSeats) {}