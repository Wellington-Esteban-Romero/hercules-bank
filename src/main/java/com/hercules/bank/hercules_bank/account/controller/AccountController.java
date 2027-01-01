package com.hercules.bank.hercules_bank.account.controller;

import com.hercules.bank.hercules_bank.account.dto.AccountMapper;
import com.hercules.bank.hercules_bank.account.dto.AccountResponse;
import com.hercules.bank.hercules_bank.account.dto.CreateAccountRequest;
import com.hercules.bank.hercules_bank.account.model.Account;
import com.hercules.bank.hercules_bank.account.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final AccountMapper accountMapper;

    @PostMapping
    public ResponseEntity<AccountResponse> create (@Valid @RequestBody CreateAccountRequest request) {
        Account account = accountMapper.toEntity(request);
        Account saved = accountService.create(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(accountMapper.toResponse(saved));
    }

    @GetMapping
    public ResponseEntity<List<AccountResponse>> findAll () {
        List<AccountResponse> accounts = accountService.findAll()
                .stream()
                .map(accountMapper::toResponse)
                .toList();

        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> findById (@PathVariable Long id) {
        return ResponseEntity.ok(accountMapper.toResponse(accountService.findById(id)));
    }

}
