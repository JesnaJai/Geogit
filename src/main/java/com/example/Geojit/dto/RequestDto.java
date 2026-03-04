package com.example.Geojit.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RequestDto {

    @NotBlank
    private String customerName;

    @NotNull
    @Positive
    private Double amount;
    private String status;
}
