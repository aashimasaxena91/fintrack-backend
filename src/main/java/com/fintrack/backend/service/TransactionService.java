package com.fintrack.backend.service;

import com.fintrack.backend.dto.TransactionRequestDTO;
import com.fintrack.backend.dto.TransactionResponseDTO;
import com.fintrack.backend.model.Transaction;
import com.fintrack.backend.model.User;
import com.fintrack.backend.repository.TransactionRepository;
import com.fintrack.backend.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService (TransactionRepository transactionRepository, UserRepository userRepository){
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    private User getLoggedInUser() {
        String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                .getAuthentication()).getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public TransactionResponseDTO addTransaction(TransactionRequestDTO dto){
        User user = getLoggedInUser();
        Transaction transaction = mapToEntity(dto);
        transaction.setUser(user);
        return mapToDTO(transactionRepository.save(transaction));
    }

    public List<TransactionResponseDTO> getAllTransactions(){
        User user = getLoggedInUser();
        return transactionRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public void deleteTransactionById(Long id){
        User user = getLoggedInUser();
        Transaction existingTransaction = transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new NoSuchElementException("Transaction not found or not yours"));

        transactionRepository.delete(existingTransaction);
    }

    public TransactionResponseDTO updateTransactionById(Long id, TransactionRequestDTO dto) {
        User user = getLoggedInUser();

        Transaction existingTransaction = transactionRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new NoSuchElementException("Transaction not found or not yours"));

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
        dto.setId(t.getId());
        dto.setUser(t.getUser());
        return dto;
    }
}
