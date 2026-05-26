package com.financetracker.backend.mapper;

import com.financetracker.backend.dto.TransactionRequestDto;
import com.financetracker.backend.dto.TransactionResponseDto;
import com.financetracker.backend.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionResponseDto toResponseDto(Transaction t) {
        return new TransactionResponseDto(
                t.getId(),
                t.getAmount(),
                t.getDescription(),
                t.getCategory(),
                t.getDate()
        );
    }

    public Transaction toEntity(TransactionRequestDto dto) {
        Transaction t = new Transaction();
        t.setAmount(dto.getAmount());
        t.setDescription(dto.getDescription());
        t.setCategory(dto.getCategory());
        t.setDate(dto.getDate());
        return t;
    }
}