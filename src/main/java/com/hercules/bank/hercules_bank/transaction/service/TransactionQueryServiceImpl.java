package com.hercules.bank.hercules_bank.transaction.service;

import com.hercules.bank.hercules_bank.transaction.model.Transaction;
import com.hercules.bank.hercules_bank.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionQueryServiceImpl implements TransactionQueryService {

    private final TransactionRepository transactionRepository;

    @Override
    public List<Transaction> getTransactions(Long accountId) {
        return transactionRepository
                .findBySourceAccountIdOrTargetAccountId(accountId, accountId); //me traiga todas las operacion donde envio dinero o recibo dinero
    }


}
