package com.hercules.bank.hercules_bank.account.service;

import com.hercules.bank.hercules_bank.account.model.Account;

import java.util.List;

public interface AccountService {

    Account create (Account account);
    List<Account> findAll ();
    Account findById (Long id);
}
