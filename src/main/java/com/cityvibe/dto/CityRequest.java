package com.cityvibe.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
public class CityRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String state;
    @NotBlank
    private String country = "India";
    @NotNull @DecimalMin("-90") @DecimalMax("90")
    private BigDecimal latitude;
    @NotNull @DecimalMin("-180") @DecimalMax("180")
    private BigDecimal longitude;
}