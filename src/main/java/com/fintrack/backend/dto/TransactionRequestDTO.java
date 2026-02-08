package com.fintrack.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TransactionRequestDTO {

    @NotBlank
    private String title;

    @Positive
    private double amount;

    @NotBlank
    private String type;

    @NotBlank
    private String category;

    @NotNull
    private LocalDate date;
}
