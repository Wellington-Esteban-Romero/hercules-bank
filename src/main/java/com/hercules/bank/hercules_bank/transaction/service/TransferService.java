package com.hercules.bank.hercules_bank.transaction.service;

import com.hercules.bank.hercules_bank.transaction.model.Transaction;

import java.math.BigDecimal;

public interface TransferService {
    Transaction execute(Long fromId, Long toId, BigDecimal amount);
}
