package com.omni.GenerateRequestTime.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.GenerateRequestTime.entity.AccountHolder;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class MiddleWareServiceImpl implements MiddleWareService{
    private final ObjectMapper mapper;
    private final String path;

    // Default constructor uses default path and ObjectMapper
    public MiddleWareServiceImpl() {
        this.mapper = new ObjectMapper();
        this.path = "src/main/resources/AccountHolders.json";
    }

    // Constructor for testing to inject path and ObjectMapper
    public MiddleWareServiceImpl(String path, ObjectMapper mapper) {
        this.mapper = mapper;
        this.path = path;
    }


    @Override
    public List<AccountHolder> readAccountHolders() {
        try{
            File file  = new File(path);
            if(!file.exists())
                return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<AccountHolder>>() {});
        }catch(Exception e){
            throw new RuntimeException("Error reading json file",e);
        }
    }

    @Override
    public void writeAccountHolder(List<AccountHolder> accountHolders) {
        try{
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(path),accountHolders);
        }catch (Exception e){
            throw new RuntimeException("Error Writing json file",e);
        }
    }


}
