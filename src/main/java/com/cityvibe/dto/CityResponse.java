package com.cityvibe.dto;

import java.math.BigDecimal;
import lombok.*;

@Getter
@Setter
public class CityResponse {
    private Long id;
    private String name;
    private String state;
    private String country;
    private BigDecimal latitude;
    private BigDecimal longitude;
}