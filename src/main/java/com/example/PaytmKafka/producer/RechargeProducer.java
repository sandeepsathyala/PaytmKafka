package com.example.PaytmKafka.producer;

import com.example.PaytmKafka.constants.KafkaConstants;
import com.example.PaytmKafka.dto.RechargeRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class RechargeProducer {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendRechargeRequest(RechargeRequestDTO dto) {
        kafkaTemplate.send(KafkaConstants.TOPIC_RECHARGE, dto);
        System.out.println("Sent Recharge Request to Kafka: " + dto);
    }
}
