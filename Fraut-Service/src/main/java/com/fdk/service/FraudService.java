package com.fdk.service;

import com.fdk.model.Fraud;
import com.fdk.model.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FraudService {

    private KafkaTemplate<String,Fraud> kafkaTemplate;

    public FraudService(KafkaTemplate<String, Fraud> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "transaction",groupId = "fraud-group")
    public void consumeTransaction(Transaction transaction){
        System.out.println("Received transaction.."+transaction);

        if(transaction.getAmount() > 10000){
            Fraud fraud= new Fraud(
                    transaction.getTransactionId(),
                    transaction.getAccountId(),
                    "High value transaction detected",
                    LocalDateTime.now().toString()
            );
            kafkaTemplate.send("fraud-detection",fraud);
            System.out.println("Fraud detected.."+fraud);
        }
    }
}
