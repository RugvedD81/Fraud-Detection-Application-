package com.fdk.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Fraud {

    private String transactionId;
    private String accountId;
    private String reason;
    private String timestamp;
}
