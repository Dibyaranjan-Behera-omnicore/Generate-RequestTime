package com.omni.GenerateRequestTime.service;

import com.omni.GenerateRequestTime.entity.AccountHolder;

import java.util.List;

public interface MiddleWareService {


    List<AccountHolder> readAccountHolders();

    void writeAccountHolder(List<AccountHolder> accountHolders);
}
