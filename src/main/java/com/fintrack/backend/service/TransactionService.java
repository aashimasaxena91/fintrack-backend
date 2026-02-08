package com.fintrack.backend.service;

import com.fintrack.backend.dto.TransactionRequestDTO;
import com.fintrack.backend.dto.TransactionResponseDTO;
import com.fintrack.backend.model.Transaction;
import com.fintrack.backend.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public TransactionService (TransactionRepository transactionRepository){
        this.transactionRepository = transactionRepository;
    }

    public TransactionResponseDTO addTransaction(TransactionRequestDTO dto){

        Transaction transaction = mapToEntity(dto);
        return mapToDTO(transactionRepository.save(transaction));

    }

    public List<TransactionResponseDTO> getAllTransactions(){
        return transactionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public void deleteTransaction(Long id){
        transactionRepository.deleteById(id);
    }

    public TransactionResponseDTO updateTransactionById(Long id, TransactionRequestDTO dto) {
        Transaction existingTransaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        existingTransaction.setAmount(dto.getAmount());
        existingTransaction.setDate(dto.getDate());
        existingTransaction.setCategory(dto.getCategory());
        existingTransaction.setTitle(dto.getTitle());
        existingTransaction.setType(dto.getType());

        return mapToDTO(transactionRepository.save(existingTransaction));
    }

    //DTO to ENTITY
    private Transaction mapToEntity(TransactionRequestDTO dto){
        Transaction t = new Transaction();
        t.setTitle(dto.getTitle());
        t.setAmount(dto.getAmount());
        t.setType(dto.getType());
        t.setCategory(dto.getCategory());
        t.setDate(dto.getDate());
        return t;
    }

    //Entity to DTO
    private TransactionResponseDTO mapToDTO(Transaction t){
        TransactionResponseDTO dto = new TransactionResponseDTO();
        dto.setTitle(t.getTitle());
        dto.setAmount(t.getAmount());
        dto.setType(t.getType());
        dto.setCategory(t.getCategory());
        dto.setDate(t.getDate());
        return dto;
    }
}
