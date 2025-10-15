package com.omni.GenerateRequestTime.service;

import com.omni.GenerateRequestTime.entity.AccountHolder;

import java.util.List;

public interface AccountHolderService {

    List<AccountHolder> getAllAccountHolders();
    AccountHolder getAccountHolderById(Long id);
    AccountHolder saveAccountHolder(AccountHolder accountHolder);

    AccountHolder updateAccountHolderById(Long id, AccountHolder accountHolder);
    void deleteAccountHolderById(Long id);
}
