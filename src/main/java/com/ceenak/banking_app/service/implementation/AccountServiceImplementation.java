package com.ceenak.banking_app.service.implementation;
import com.ceenak.banking_app.dto.AccountDto;
import com.ceenak.banking_app.dto.FundsTransferDto;
import com.ceenak.banking_app.entity.Account;
import com.ceenak.banking_app.entity.mapper.AccountMapper;
import com.ceenak.banking_app.exceptions.AccountNotFoundException;
import com.ceenak.banking_app.exceptions.InsufficientFundsException;
import com.ceenak.banking_app.repository.AccountRepository;
import com.ceenak.banking_app.service.AccountService;
import com.ceenak.banking_app.utils.AccountNumberGenerator;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;


@Service
public class AccountServiceImplementation implements AccountService {
    private AccountRepository accountRepository;

    public AccountServiceImplementation(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public Account findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    @Override
    public AccountDto updateBalance(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account accountToBeUpdated = accountRepository.findByAccountNumber(account.getAccountNumber());

        if (accountToBeUpdated == null) {
            throw new AccountNotFoundException("Account not found for account number: " + account.getAccountNumber());
        }

        accountToBeUpdated.setBalance(account.getBalance() + accountToBeUpdated.getBalance());
        accountRepository.save(accountToBeUpdated);
        return AccountMapper.mapToAccountDto(accountToBeUpdated);
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);

        // Generate a unique account number
        String accountNumber;
        do {
            accountNumber = AccountNumberGenerator.generateAccountNumber();
        } while (this.findByAccountNumber(accountNumber) != null);

        // Set the generated account number
        account.setAccountNumber(accountNumber);

        Account savecaccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savecaccount);
    }

    @Override
    @Transactional
    public AccountDto transferFunds(FundsTransferDto fundsTransferDto) {

        // Validate input
        if (fundsTransferDto.getSenderAccountNumber() == null) {
            throw new AccountNotFoundException("From account must not be null");
        }
        if (fundsTransferDto.getReceiverAccountNumber() == null) {
            throw new AccountNotFoundException("To account must not be null");
        }
        if (fundsTransferDto.getTransferAmount() == null) {
            throw new AccountNotFoundException("Amount must not be null");
        }
        if (fundsTransferDto.getTransferAmount() <= 0) {
            throw new AccountNotFoundException("Amount must be positive");
        }
        // Fetch sender and receiver account details from the repository using account numbers
        Account senderDetails = accountRepository.findByAccountNumber(fundsTransferDto.getSenderAccountNumber());
        Account receiverDetails = accountRepository.findByAccountNumber(fundsTransferDto.getReceiverAccountNumber());

        // Check if the sender account exists
        if (senderDetails == null) {
            throw new AccountNotFoundException("Sender account not found.");
        }

        // Check if the receiver account exists
        if (receiverDetails == null) {
            throw new AccountNotFoundException("Receiver account not found.");
        }

        // Get sender's balance and check if sufficient funds are available for the transfer
        double senderBal = senderDetails.getBalance();
        double transferAmount = fundsTransferDto.getTransferAmount();

        if (senderBal < transferAmount) {
            throw new InsufficientFundsException("Sender has insufficient funds.");
        }

        // Proceed with the transfer
        // 1. Deduct funds from the sender's account
        senderDetails.setBalance(senderBal - transferAmount);

        // 2. Add funds to the receiver's account
        double receiverBal = receiverDetails.getBalance();
        receiverDetails.setBalance(receiverBal + transferAmount);

        // Save the updated accounts back to the repository
        accountRepository.save(senderDetails);
        accountRepository.save(receiverDetails);

        // Optionally, log the transaction or update a transaction history table

        // Convert the updated sender details to AccountDto to return
        return new AccountDto(senderDetails.getId(), senderDetails.getAccountHolderName(), senderDetails.getBalance(), senderDetails.getAccountNumber());
    }
}
