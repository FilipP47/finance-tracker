//package com.financetracker.backend.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.financetracker.backend.dto.TransactionRequestDto;
//import com.financetracker.backend.dto.TransactionResponseDto;
//import com.financetracker.backend.exception.ResourceNotFoundException;
//import com.financetracker.backend.model.Category;
//import com.financetracker.backend.service.TransactionService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//import static org.mockito.Mockito.doThrow;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(TransactionController.class)
//class TransactionControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private TransactionService service;
//
//    private TransactionResponseDto responseDto;
//    private TransactionRequestDto requestDto;
//
//    @BeforeEach
//    void setUp() {
//        responseDto = new TransactionResponseDto(
//                1L,
//                new BigDecimal("45.50"),
//                "Zakupy spożywcze",
//                Category.FOOD,
//                LocalDate.of(2025, 1, 15)
//        );
//
//        requestDto = new TransactionRequestDto();
//        requestDto.setAmount(new BigDecimal("45.50"));
//        requestDto.setDescription("Zakupy spożywcze");
//        requestDto.setCategory(Category.FOOD);
//        requestDto.setDate(LocalDate.of(2025, 1, 15));
//    }
//
//    @Test
//    void shouldReturnAllTransactions() throws Exception {
//        when(service.getAllTransactions()).thenReturn(List.of(responseDto));
//
//        mockMvc.perform(get("/api/transactions"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].description").value("Zakupy spożywcze"))
//                .andExpect(jsonPath("$[0].category").value("FOOD"));
//    }
//
//    @Test
//    void shouldReturnTransactionById() throws Exception {
//        when(service.getTransactionById(1L)).thenReturn(responseDto);
//
//        mockMvc.perform(get("/api/transactions/1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1))
//                .andExpect(jsonPath("$.amount").value(45.50));
//    }
//
//    @Test
//    void shouldCreateTransaction() throws Exception {
//        when(service.createTransaction(any())).thenReturn(responseDto);
//
//        mockMvc.perform(post("/api/transactions")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(requestDto)))
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.description").value("Zakupy spożywcze"));
//    }
//
//    @Test
//    void shouldReturn404WhenTransactionNotFound() throws Exception {
//        when(service.getTransactionById(99L))
//                .thenThrow(new ResourceNotFoundException("Transaction not found with id: 99"));
//
//        mockMvc.perform(get("/api/transactions/99"))
//                .andExpect(status().isNotFound())
//                .andExpect(jsonPath("$.status").value(404))        // było: brak
//                .andExpect(jsonPath("$.message").exists())         // było: brak
//                .andExpect(jsonPath("$.timestamp").exists());      // było: brak
//    }
//
//    @Test
//    void shouldReturn400WhenRequestInvalid() throws Exception {
//        TransactionRequestDto invalid = new TransactionRequestDto();
//
//        mockMvc.perform(post("/api/transactions")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(invalid)))
//                .andExpect(status().isBadRequest())
//                .andExpect(jsonPath("$.status").value(400));       // było: brak
//    }
//
//    @Test
//    void shouldDeleteTransaction() throws Exception {
//        mockMvc.perform(delete("/api/transactions/1"))
//                .andExpect(status().isNoContent());
//    }
//
//    @Test
//    void shouldReturn404WhenDeletingNonExistent() throws Exception {
//        doThrow(new ResourceNotFoundException("Transaction not found with id: 99"))
//                .when(service).deleteTransaction(99L);
//
//        mockMvc.perform(delete("/api/transactions/99"))
//                .andExpect(status().isNotFound());
//    }
//}