package com.omni.GenerateRequestTime;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.GenerateRequestTime.controller.AccountHolderController;
import com.omni.GenerateRequestTime.entity.AccountHolder;
import com.omni.GenerateRequestTime.service.AccountHolderService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@Slf4j
@WebMvcTest(AccountHolderController.class)
public class AccountHolderControllerTest {
    @MockitoBean
    private AccountHolderService accountHolderService;
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void saveAccountHolderTest() throws Exception{
        AccountHolder newAccountHolder = new AccountHolder(null,"Sunil","saving",1234512345L,null);
        AccountHolder savedAccountHolder = new AccountHolder(1L,"Sunil","saving",1234512345L,"20250909183125368");

        Mockito.when(accountHolderService.saveAccountHolder(any(AccountHolder.class))).thenReturn(savedAccountHolder);

        mockMvc.perform(post("/api/accountHolder")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newAccountHolder)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Sunil"))
                .andExpect(jsonPath("$.requestTime").value("20250909183125368"));
    }

    @Test
    void getAllAccountHolderTest() throws Exception{
        List<AccountHolder> accountHolders = Arrays.asList(new AccountHolder(1L,"Akash","Saving",1111111111L,"20250909183125368"),
                new AccountHolder(2L,"Bikash","Current",2222222222L,"20250909183125380"));

        Mockito.when(accountHolderService.getAllAccountHolders()).thenReturn(accountHolders);

        mockMvc.perform(get("/api/accountHolder"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void getAccountHolderByIdTest() throws Exception{
        AccountHolder accountHolder = new AccountHolder(1L,"Sam","Saving",1234512345L,"20250909183125368");

        Mockito.when(accountHolderService.getAccountHolderById(1L)).thenReturn(accountHolder);

        mockMvc.perform(get("/api/accountHolder/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Sam"));
    }

    @Test
    void updateAccountHolderByIdTest() throws Exception{
        AccountHolder accountHolder = new AccountHolder(null,"Ram","Saving",2222222222L,null);
        AccountHolder updatedAccountHolder = new AccountHolder(1L,"Ram1","Current",3333333333L,"20250909183125368");

        Mockito.when(accountHolderService.updateAccountHolderById(eq(1L),any(AccountHolder.class))).thenReturn(updatedAccountHolder);

        mockMvc.perform(put("/api/accountHolder/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(accountHolder)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ram1"))
                .andExpect(jsonPath("$.accountType").value("Current"));
    }

    @Test
    void deleteAccountHolderByIdTest() throws Exception{
        AccountHolder accountHolder = new AccountHolder(1L,"Bapi","Saving",3333333333L,"20250909183125368");

        Mockito.doNothing().when(accountHolderService).deleteAccountHolderById(1L);

        mockMvc.perform(delete("/api/accountHolder/1"))
                .andExpect(status().isOk()).andExpect(content().string("AccountHolder Deleted Successfully.."));
    }
}
