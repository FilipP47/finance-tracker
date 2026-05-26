package com.financetracker.backend.dto;

import com.financetracker.backend.model.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class TransactionRequestDto {

    @NotNull
    private BigDecimal amount;

    @NotBlank
    private String description;

    @NotNull
    private Category category;

    @NotNull
    private LocalDate date;
}