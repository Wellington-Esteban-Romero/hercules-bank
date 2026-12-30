package com.hercules.bank.hercules_bank.transaction.service;

import com.hercules.bank.hercules_bank.transaction.model.Transaction;

import java.util.List;

public interface TransactionQueryService {

    List<Transaction> getTransactions(Long accountId);
}
