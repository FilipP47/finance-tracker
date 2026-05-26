package com.financetracker.backend.service;

import com.financetracker.backend.dto.TransactionRequestDto;
import com.financetracker.backend.dto.TransactionResponseDto;

import java.util.List;

public interface TransactionService {
    List<TransactionResponseDto> getAllTransactions();
    TransactionResponseDto getTransactionById(Long id);
    TransactionResponseDto createTransaction(TransactionRequestDto dto);
    TransactionResponseDto updateTransaction(Long id, TransactionRequestDto dto);
    void deleteTransaction(Long id);
}