package com.financetracker.backend.dto;

import com.financetracker.backend.model.Category;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class TransactionResponseDto {
    private Long id;
    private BigDecimal amount;
    private String description;
    private Category category;
    private LocalDate date;
}