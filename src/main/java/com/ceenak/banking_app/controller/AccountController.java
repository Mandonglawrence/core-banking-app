package com.ceenak.banking_app.controller;

import com.ceenak.banking_app.dto.AccountDto;
import com.ceenak.banking_app.dto.FundsTransferDto;
import com.ceenak.banking_app.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

//    Add Account Rest API
    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return  new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    @PostMapping("/transfer")
    public ResponseEntity<AccountDto> transferFunds(@RequestBody FundsTransferDto fundsTransferDto){
        return  new ResponseEntity<>(accountService.transferFunds(fundsTransferDto), HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<AccountDto> updateAccountBalance(@RequestBody AccountDto accountDto){
        return  new ResponseEntity<>(accountService.updateBalance(accountDto), HttpStatus.OK);
    }
}
