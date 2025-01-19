package com.ceenak.banking_app.service.implementation;
import com.ceenak.banking_app.dto.AccountDto;
import com.ceenak.banking_app.entity.Account;
import com.ceenak.banking_app.entity.mapper.AccountMapper;
import com.ceenak.banking_app.repository.AccountRepository;
import com.ceenak.banking_app.service.AccountService;
import com.ceenak.banking_app.utils.AccountNumberGenerator;
import org.springframework.stereotype.Service;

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
}
