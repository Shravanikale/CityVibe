package com.cityvibe.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.cityvibe.entity.*;

public record EventResponse(Long id, String title, Category category, String description,
        String city, String organizer, String venueName, String address,
        BigDecimal latitude, BigDecimal longitude, LocalDateTime startTime,
        LocalDateTime endTime, BigDecimal ticketPrice, int availableSeats, Status status) {}