package com.omni.GenerateRequestTime.controller;

import com.omni.GenerateRequestTime.entity.AccountHolder;
import com.omni.GenerateRequestTime.service.AccountHolderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accountHolder")
public class AccountHolderController {

    private final AccountHolderService accountHolderService;

    public AccountHolderController(AccountHolderService accountHolderService){
        this.accountHolderService = accountHolderService;
    }

    @PostMapping
    public ResponseEntity<AccountHolder> createAccountHolder(@RequestBody AccountHolder accountHolder){
        return new ResponseEntity<>(accountHolderService.saveAccountHolder(accountHolder), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AccountHolder>> getAllAccountHolders(){
        return new ResponseEntity<>(accountHolderService.getAllAccountHolders(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountHolder> getAccountHolderById(@PathVariable Long id){
        return new ResponseEntity<>(accountHolderService.getAccountHolderById(id),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AccountHolder> updateAccountHolder(@PathVariable Long id, @RequestBody AccountHolder accountHolder){
        return new ResponseEntity<>(accountHolderService.updateAccountHolderById(id, accountHolder), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccountHolderById(@PathVariable Long id){
        accountHolderService.deleteAccountHolderById(id);
        return new ResponseEntity<>("AccountHolder Deleted Successfully..",HttpStatus.OK);
    }

}
