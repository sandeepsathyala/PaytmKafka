package com.example.PaytmKafka.consumer;

import com.example.PaytmKafka.constants.KafkaConstants;
import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import com.example.PaytmKafka.service.BillPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BillPaymentConsumer {

    @Autowired
    private BillPaymentService billPaymentService;

    @KafkaListener(topics = KafkaConstants.TOPIC_BILL_PAYMENT, groupId = KafkaConstants.GROUP_ID_BILL_PAYMENT)
    public void listenBillPayment(BillPaymentRequestDto dto) {
        System.out.println("Received Bill Payment Request: " + dto);
        billPaymentService.handleBillPayment(dto);
    }
}
