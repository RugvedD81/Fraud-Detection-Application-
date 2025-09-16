package com.fdk.controller;

import com.fdk.model.Transaction;
import com.fdk.service.TransactionProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    private TransactionProducer transactionProducer;


    @PostMapping
    public String createTransaction(@RequestBody Transaction transaction){
        transactionProducer.sendTransaction(transaction);
        return "Transaction published.."+transaction.getTransactionId();
    }
}
