package com.fintrack.backend.dto;

import com.fintrack.backend.model.User;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TransactionResponseDTO {
    private Long id;
    private String title;
    private Double amount;
    private String type;
    private String category;
    private LocalDate date;
    private User user;
}