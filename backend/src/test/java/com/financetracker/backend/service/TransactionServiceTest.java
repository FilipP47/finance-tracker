package com.financetracker.backend.service;

import com.financetracker.backend.dto.TransactionRequestDto;
import com.financetracker.backend.dto.TransactionResponseDto;
import com.financetracker.backend.exception.ResourceNotFoundException;
import com.financetracker.backend.mapper.TransactionMapper;
import com.financetracker.backend.model.Category;
import com.financetracker.backend.model.Transaction;
import com.financetracker.backend.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private TransactionRepository repository;

    @Mock
    private TransactionMapper mapper;

    @InjectMocks
    private TransactionServiceImpl service;

    private Transaction transaction;
    private TransactionRequestDto requestDto;
    private TransactionResponseDto responseDto;

    @BeforeEach
    void setUp() {
        transaction = new Transaction(
                1L,
                new BigDecimal("45.50"),
                "Zakupy spożywcze",
                Category.FOOD,
                LocalDate.of(2025, 1, 15),
                null
        );

        requestDto = new TransactionRequestDto();
        requestDto.setAmount(new BigDecimal("45.50"));
        requestDto.setDescription("Zakupy spożywcze");
        requestDto.setCategory(Category.FOOD);
        requestDto.setDate(LocalDate.of(2025, 1, 15));

        responseDto = new TransactionResponseDto(
                1L,
                new BigDecimal("45.50"),
                "Zakupy spożywcze",
                Category.FOOD,
                LocalDate.of(2025, 1, 15)
        );
    }

    // --- getAllTransactions ---

    @Test
    void shouldReturnAllTransactions() {
        when(repository.findAll()).thenReturn(List.of(transaction));
        when(mapper.toResponseDto(transaction)).thenReturn(responseDto);

        List<TransactionResponseDto> result = service.getAllTransactions();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getDescription()).isEqualTo("Zakupy spożywcze");
        verify(mapper, times(1)).toResponseDto(transaction);
    }

    @Test
    void shouldReturnEmptyListWhenNoTransactions() {
        when(repository.findAll()).thenReturn(List.of());

        List<TransactionResponseDto> result = service.getAllTransactions();

        assertThat(result).isEmpty();
        verify(mapper, never()).toResponseDto(any());
    }

    // --- getTransactionById ---

    @Test
    void shouldReturnTransactionById() {
        when(repository.findById(1L)).thenReturn(Optional.of(transaction));
        when(mapper.toResponseDto(transaction)).thenReturn(responseDto);

        TransactionResponseDto result = service.getTransactionById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getAmount()).isEqualByComparingTo("45.50");
    }

    @Test
    void shouldThrowWhenTransactionNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.getTransactionById(99L));

        verify(mapper, never()).toResponseDto(any());
    }

    // --- createTransaction ---

    @Test
    void shouldCreateTransaction() {
        when(mapper.toEntity(requestDto)).thenReturn(transaction);
        when(repository.save(transaction)).thenReturn(transaction);
        when(mapper.toResponseDto(transaction)).thenReturn(responseDto);

        TransactionResponseDto result = service.createTransaction(requestDto);

        assertThat(result.getDescription()).isEqualTo("Zakupy spożywcze");
        verify(mapper, times(1)).toEntity(requestDto);
        verify(repository, times(1)).save(transaction);
        verify(mapper, times(1)).toResponseDto(transaction);
    }

    // --- updateTransaction ---

    @Test
    void shouldUpdateTransaction() {
        when(repository.findById(1L)).thenReturn(Optional.of(transaction));
        when(repository.save(transaction)).thenReturn(transaction);
        when(mapper.toResponseDto(transaction)).thenReturn(responseDto);

        TransactionResponseDto result = service.updateTransaction(1L, requestDto);

        assertThat(result.getId()).isEqualTo(1L);
        verify(repository, times(1)).save(transaction);
    }

    @Test
    void shouldThrowWhenUpdatingNonExistentTransaction() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.updateTransaction(99L, requestDto));

        verify(repository, never()).save(any());
    }

    // --- deleteTransaction ---

    @Test
    void shouldDeleteTransaction() {
        when(repository.findById(1L)).thenReturn(Optional.of(transaction));

        service.deleteTransaction(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowWhenDeletingNonExistentTransaction() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.deleteTransaction(99L));

        verify(repository, never()).deleteById(any());
    }
}