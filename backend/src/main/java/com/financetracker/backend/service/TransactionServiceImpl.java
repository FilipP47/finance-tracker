package com.financetracker.backend.service;

import com.financetracker.backend.dto.TransactionRequestDto;
import com.financetracker.backend.dto.TransactionResponseDto;
import com.financetracker.backend.exception.ResourceNotFoundException;
import com.financetracker.backend.model.Transaction;
import com.financetracker.backend.repository.TransactionRepository;
import com.financetracker.backend.mapper.TransactionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;
    private final TransactionMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getAllTransactions() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TransactionResponseDto createTransaction(TransactionRequestDto dto) {
        Transaction transaction = mapper.toEntity(dto);
        return mapper.toResponseDto(repository.save(transaction));
    }

    @Override
    @Transactional
    public TransactionResponseDto updateTransaction(Long id, TransactionRequestDto dto) {
        Transaction transaction = findByIdOrThrow(id);
        transaction.setAmount(dto.getAmount());
        transaction.setDescription(dto.getDescription());
        transaction.setCategory(dto.getCategory());
        transaction.setDate(dto.getDate());
        return mapper.toResponseDto(repository.save(transaction));
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionResponseDto getTransactionById(Long id) {
        return mapper.toResponseDto(findByIdOrThrow(id));
    }

    @Override
    @Transactional
    public void deleteTransaction(Long id) {
        findByIdOrThrow(id);
        repository.deleteById(id);
    }

    private Transaction findByIdOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Transaction not found with id: " + id));
    }
}