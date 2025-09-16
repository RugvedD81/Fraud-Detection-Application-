package com.fdk.service;

import com.fdk.model.Transaction;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionProducer {

    private final KafkaTemplate<String,Transaction> kafkaTemplate;

    public void sendTransaction(Transaction transaction){
        kafkaTemplate.send("transaction",transaction);
        System.out.println("Transaction produced.."+transaction);
    }
}
