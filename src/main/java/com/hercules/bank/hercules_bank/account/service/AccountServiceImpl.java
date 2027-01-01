package com.hercules.bank.hercules_bank.account.service;

import com.hercules.bank.hercules_bank.account.exception.AccountNotFoundException;
import com.hercules.bank.hercules_bank.account.model.Account;
import com.hercules.bank.hercules_bank.account.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    @Override
    public Account create (Account account) {
        return accountRepository.save(account);
    }

    @Override
    public List<Account> findAll () {
        return accountRepository.findAll();
    }

    @Override
    public Account findById (Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
    }

}
