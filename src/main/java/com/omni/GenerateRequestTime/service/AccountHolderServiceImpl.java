package com.omni.GenerateRequestTime.service;

import com.omni.GenerateRequestTime.entity.AccountHolder;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Service
public class AccountHolderServiceImpl implements AccountHolderService{

    private final MiddleWareService middleWareService;

    public AccountHolderServiceImpl(MiddleWareService middleWareService){
        this.middleWareService = middleWareService;
    }

    public static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");


        @Override
    public AccountHolder saveAccountHolder(AccountHolder accountHolder) {
        List<AccountHolder> accountHolders = middleWareService.readAccountHolders();
        if(accountHolder.getId() == null){
            Long newId = accountHolders.stream().mapToLong(AccountHolder::getId).max().orElse(0)+1;
            accountHolder.setId(newId);
        }
        if(accountHolder.getRequestTime() == null){
            String generateRequestTime = ZonedDateTime.now().format(formatter);
            accountHolder.setRequestTime(generateRequestTime);
        }

        accountHolders.removeIf(a -> a.getId().equals(accountHolder.getId()));
        accountHolders.add(accountHolder);
        middleWareService.writeAccountHolder(accountHolders);
        return accountHolder;
    }


    @Override
    public List<AccountHolder> getAllAccountHolders() {
        return middleWareService.readAccountHolders();
    }

    @Override
    public AccountHolder getAccountHolderById(Long id) {
        return middleWareService.readAccountHolders().stream()
                .filter(a -> a.getId().equals(id))
                .findFirst().
                orElseThrow(() -> new RuntimeException("AccountHolder not found"));
    }



    @Override
    public AccountHolder updateAccountHolderById(Long id, AccountHolder accountHolder) {
        AccountHolder existingAccountHolder = getAccountHolderById(id);
        existingAccountHolder.setName(accountHolder.getName());
        existingAccountHolder.setAccountType(accountHolder.getAccountType());
        existingAccountHolder.setPhone(accountHolder.getPhone());
        return saveAccountHolder(existingAccountHolder);
    }

    @Override
    public void deleteAccountHolderById(Long id) {
        List<AccountHolder> accountHolders = middleWareService.readAccountHolders();
        accountHolders.removeIf(a -> a.getId().equals(id));
        middleWareService.writeAccountHolder(accountHolders);
    }
}
