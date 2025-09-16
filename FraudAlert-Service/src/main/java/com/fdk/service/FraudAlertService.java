package com.fdk.service;

import com.fdk.model.Fraud;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class FraudAlertService {

    @KafkaListener(topics = "fraud-detection",groupId = "fraudAlert-group")
    public void consumeFraudAlert(Fraud fraud){
        System.out.println("Fraud alert received.."+fraud);

    }
}
