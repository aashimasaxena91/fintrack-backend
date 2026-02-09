package com.fintrack.backend.controller;

import com.fintrack.backend.dto.TransactionRequestDTO;
import com.fintrack.backend.dto.TransactionResponseDTO;
import com.fintrack.backend.model.Transaction;
import com.fintrack.backend.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin("*")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    @GetMapping("/test")
    public String test() {
        return "Transaction API working!";
    }
    @PostMapping
    public TransactionResponseDTO addTransaction(@Valid @RequestBody TransactionRequestDTO transactionRequestDTO){
        return transactionService.addTransaction(transactionRequestDTO);
    }

    @GetMapping
    public List<TransactionResponseDTO> getAllTransactions(){
        return transactionService.getAllTransactions();
    }

    @DeleteMapping("/{id}")
    public void deleteTransactionById(@PathVariable Long id){
        transactionService.deleteTransactionById(id);
    }

    @PutMapping("/{id}")
    public TransactionResponseDTO updateTransactionById(@PathVariable Long id,@Valid @RequestBody TransactionRequestDTO transactionRequestDTO){
        return transactionService.updateTransactionById(id, transactionRequestDTO);
    }
}
