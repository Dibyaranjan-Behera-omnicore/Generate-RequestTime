package com.omni.GenerateRequestTime;

import com.omni.GenerateRequestTime.entity.AccountHolder;
import com.omni.GenerateRequestTime.service.AccountHolderService;
import com.omni.GenerateRequestTime.service.MiddleWareService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AccountHolderServiceTest {
    @Autowired
    private AccountHolderService accountHolderService;
    @Autowired
    private MiddleWareService middleWareService;

    @BeforeEach
    void setUp(){
        middleWareService.writeAccountHolder(new ArrayList<>());
        accountHolderService.saveAccountHolder(new AccountHolder(1L,"Dibya","Saving",1111111111L,"20250909183125368"));
    }

    @Test
    void createAccountHolderTest(){
        AccountHolder accountHolder = new AccountHolder(null,"Bapi","Saving",2222222222L,"20250909183125390");
        AccountHolder newAccountHolder =  accountHolderService.saveAccountHolder(accountHolder);

        assertNotNull(newAccountHolder.getId());
        assertEquals("Bapi",newAccountHolder.getName());
    }

    @Test
    void getAllAccountHolderTest(){
        List<AccountHolder> accountHolders = Arrays.asList(new AccountHolder(null,"Akash","Saving",2222222222L,null),
                new AccountHolder(null,"Biksah","Saving",3333333333L,null));
        for(AccountHolder accountHolder : accountHolders){
            accountHolderService.saveAccountHolder(accountHolder);
        }
        assertEquals(2,accountHolders.size());
    }

    @Test
    void getAccountHolderByIdTest(){
        AccountHolder found = accountHolderService.getAccountHolderById(1L);

        assertEquals("Dibya",found.getName());
    }

    @Test
    void updateAccountHolderByIdTest(){
        AccountHolder accountHolder = new AccountHolder(null,"Dibya3","Current",1234567890L,"20250909183125368");
        AccountHolder updatedAccountHolder = accountHolderService.updateAccountHolderById(1L,accountHolder);

        assertEquals("Dibya3",updatedAccountHolder.getName());
    }

    @Test
    void deleteAccountHolderByIdTest(){
        accountHolderService.deleteAccountHolderById(1L);
        List<AccountHolder> accountHolders = accountHolderService.getAllAccountHolders();

        assertTrue(accountHolders.isEmpty());
    }
}
