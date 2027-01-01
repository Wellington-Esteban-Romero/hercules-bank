package com.hercules.bank.hercules_bank.transaction.service;

import com.hercules.bank.hercules_bank.account.exception.AccountNotFoundException;
import com.hercules.bank.hercules_bank.account.model.Account;
import com.hercules.bank.hercules_bank.transaction.exception.AccountNotActiveException;
import com.hercules.bank.hercules_bank.transaction.exception.InsufficientFoundException;
import com.hercules.bank.hercules_bank.transaction.model.Transaction;
import com.hercules.bank.hercules_bank.account.repository.AccountRepository;
import com.hercules.bank.hercules_bank.transaction.repository.TransactionRepository;
import com.hercules.bank.hercules_bank.transaction.service.fee.FeeCalculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransferServiceImpl implements TransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final List<FeeCalculator> feeCalculators;

    @Override
    @Transactional
    public Transaction  execute(Long fromId, Long toId, BigDecimal amount) {
        // Buscar cuentas
        Account from = accountRepository.findById(fromId)
                .orElseThrow(() -> new AccountNotFoundException(fromId));
        Account to = accountRepository.findById(toId)
                .orElseThrow(() -> new AccountNotFoundException(toId));

        // Validar que la cuenta esté activa
        if (!"ACTIVE".equals(from.getStatus())) {
            throw new AccountNotActiveException(from.getId(), from.getStatus());
        }
        if (!"ACTIVE".equals(to.getStatus())) {
            throw new AccountNotActiveException(from.getId(), from.getStatus());
        }

        // Validar fondos
        if (from.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFoundException("Fondos insuficientes");
        }

        // Calcular comisión
        BigDecimal fee = feeCalculators.stream()
                .filter(feeCalculator -> feeCalculator.supports(from.getType()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No hay calculador para el tipo" + from.getType()))
                .calculate(amount);

        // Actualizar saldos
        from.setBalance(from.getBalance().subtract(amount).subtract(fee));
        to.setBalance(to.getBalance().add(amount));
        accountRepository.save(from);
        accountRepository.save(to);

        // Crear transacción
        Transaction transaction = new Transaction();
        transaction.setType("TRANSFER");
        transaction.setSourceAccountId(fromId);
        transaction.setTargetAccountId(toId);
        transaction.setAmount(amount);
        transaction.setFee(fee);
        transaction.setStatus("EXECUTED");

        return transactionRepository.save(transaction);
    }

}
