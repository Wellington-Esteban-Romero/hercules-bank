package com.hercules.bank.hercules_bank.transaction.controller;

import com.hercules.bank.hercules_bank.transaction.dto.TransactionMapper;
import com.hercules.bank.hercules_bank.transaction.dto.TransactionResponse;
import com.hercules.bank.hercules_bank.transaction.dto.TransferRequest;
import com.hercules.bank.hercules_bank.transaction.model.Transaction;
import com.hercules.bank.hercules_bank.transaction.service.TransactionQueryService;
import com.hercules.bank.hercules_bank.transaction.service.TransferService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransferService transferService;
    private final TransactionQueryService transactionQueryService;
    private final TransactionMapper transactionMapper;

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer (@Valid @RequestBody TransferRequest request) {
        Transaction transaction = transactionMapper.toEntity(request);
        Transaction transactionSave = transferService.execute(transaction.getSourceAccountId(),
                transaction.getTargetAccountId(),
                transaction.getAmount());

        return ResponseEntity.ok(transactionMapper.toResponse(transactionSave));
    }

    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionResponse>> getTransactions (@PathVariable Long id) {
        return ResponseEntity.ok( transactionQueryService.getTransactions(id).stream().map(transactionMapper::toResponse).toList());
    }

}
