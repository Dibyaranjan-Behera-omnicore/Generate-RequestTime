package com.omni.GenerateRequestTime.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountHolder {

    private Long id;
    private String name;
    private String accountType;
    private Long phone;
    private String requestTime;

}
