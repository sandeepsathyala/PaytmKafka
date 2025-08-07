package com.example.PaytmKafka.controller;

import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import com.example.PaytmKafka.entity.BillPayment;
import com.example.PaytmKafka.service.BillPaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/bill")
public class BillPaymentController {

    @Autowired
    private BillPaymentService billPaymentService;

    @PostMapping
    public ResponseEntity<String> payBill(@Valid @RequestBody BillPaymentRequestDto dto) {
        billPaymentService.handleBillPayment(dto);
        return ResponseEntity.ok("Bill payment request sent to Kafka");
    }

    @GetMapping("/bills")
    public ResponseEntity<List<BillPayment>> getAllBills() {
        List<BillPayment> bills = billPaymentService.getAllBills();
        return ResponseEntity.ok(bills);
    }
}
