package com.autovulner.finance.controller;

import com.autovulner.finance.dto.CreateAccountRequest;
import com.autovulner.finance.dto.TransferRequest;
import com.autovulner.finance.model.Account;
import com.autovulner.finance.model.Transaction;
import com.autovulner.finance.service.FinanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class FinanceController {

    private final FinanceService financeService;

    public FinanceController(FinanceService financeService) {
        this.financeService = financeService;
    }

    // ---- Accounts ----

    @GetMapping("/accounts")
    public List<Account> listAccounts() {
        return financeService.getAllAccounts();
    }

    @GetMapping("/accounts/{accountNumber}")
    public Account getAccount(@PathVariable String accountNumber) {
        return financeService.getAccount(accountNumber);
    }

    @PostMapping("/accounts")
    public ResponseEntity<Account> createAccount(@Valid @RequestBody CreateAccountRequest request) {
        Account account = financeService.createAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    // ---- Transfers ----

    @PostMapping("/transfers")
    public ResponseEntity<Transaction> transfer(@Valid @RequestBody TransferRequest request) {
        Transaction tx = financeService.transfer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(tx);
    }

    // ---- Transaction History ----

    @GetMapping("/accounts/{accountNumber}/transactions")
    public List<Transaction> transactionHistory(@PathVariable String accountNumber) {
        return financeService.getTransactionHistory(accountNumber);
    }

    // ---- Global Exception Handler ----

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", ex.getMessage()));
    }
}

