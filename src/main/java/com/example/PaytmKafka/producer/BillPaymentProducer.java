package com.example.PaytmKafka.producer;

import com.example.PaytmKafka.constants.KafkaConstants;
import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class BillPaymentProducer {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendBillPaymentRequest(BillPaymentRequestDto dto) {
        kafkaTemplate.send(KafkaConstants.TOPIC_BILL_PAYMENT, dto);
        System.out.println("Sent Bill Payment Request to Kafka: " + dto);
    }
}

