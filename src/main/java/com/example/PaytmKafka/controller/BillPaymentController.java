package com.example.PaytmKafka.controller;

import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import com.example.PaytmKafka.service.BillPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bill")
public class BillPaymentController {

    @Autowired
    private BillPaymentService billPaymentService;

    @PostMapping
    public ResponseEntity<String> payBill(@RequestBody BillPaymentRequestDto dto) {
        billPaymentService.handleBillPayment(dto);
        return ResponseEntity.ok("Bill payment request sent to Kafka");
    }
}

