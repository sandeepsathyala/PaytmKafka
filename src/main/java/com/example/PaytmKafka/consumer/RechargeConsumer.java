package com.example.PaytmKafka.consumer;

import com.example.PaytmKafka.dto.RechargeRequestDTO;
import com.example.PaytmKafka.service.RechargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class RechargeConsumer {

    @Autowired
    private RechargeService rechargeService;

    @KafkaListener(topics = "recharge-topic", groupId = "paytm-group")
    public void listenRecharge(RechargeRequestDTO dto){
        System.out.println("Received Recharge Request : " + dto);
        rechargeService.handleRecharge(dto);
    }
}
