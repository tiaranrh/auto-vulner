package com.autovulner.finance.service;

import com.autovulner.finance.dto.CreateAccountRequest;
import com.autovulner.finance.dto.TransferRequest;
import com.autovulner.finance.model.Account;
import com.autovulner.finance.model.Transaction;
import com.autovulner.finance.repository.AccountRepository;
import com.autovulner.finance.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class FinanceService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public FinanceService(AccountRepository accountRepository,
                          TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Account not found: " + accountNumber));
    }

    public Account createAccount(CreateAccountRequest request) {
        Account account = new Account();
        account.setAccountNumber(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        account.setOwnerName(request.getOwnerName());
        account.setBalance(request.getInitialBalance());
        return accountRepository.save(account);
    }

    @Transactional
    public Transaction transfer(TransferRequest request) {
        Account from = getAccount(request.getFromAccountNumber());
        Account to = getAccount(request.getToAccountNumber());

        if (from.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Insufficient balance in account: "
                    + from.getAccountNumber());
        }

        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));

        accountRepository.save(from);
        accountRepository.save(to);

        Transaction tx = new Transaction();
        tx.setFromAccountNumber(request.getFromAccountNumber());
        tx.setToAccountNumber(request.getToAccountNumber());
        tx.setAmount(request.getAmount());
        tx.setDescription(request.getDescription());
        return transactionRepository.save(tx);
    }

    public List<Transaction> getTransactionHistory(String accountNumber) {
        // validate account exists
        getAccount(accountNumber);
        return transactionRepository
                .findByFromAccountNumberOrToAccountNumberOrderByCreatedAtDesc(
                        accountNumber, accountNumber);
    }
}

