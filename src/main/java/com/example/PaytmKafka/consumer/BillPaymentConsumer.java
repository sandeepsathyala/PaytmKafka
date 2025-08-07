package com.example.PaytmKafka.consumer;

import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import com.example.PaytmKafka.service.BillPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BillPaymentConsumer {
    @Autowired
    private BillPaymentService billPaymentService;

    @KafkaListener(topics = "bill-payment-topic", groupId = "paytm-group")
    public void listenBillPayment(BillPaymentRequestDto dto){
        System.out.println("Received Bill payment request : " + dto);
        billPaymentService.handleBillPayment(dto);
    }
}
