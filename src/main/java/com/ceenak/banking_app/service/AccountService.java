package com.ceenak.banking_app.service;

import com.ceenak.banking_app.dto.AccountDto;
import com.ceenak.banking_app.entity.Account;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
    Account findByAccountNumber(String accountNumber);
    AccountDto updateBalance(AccountDto accountDto);
}
