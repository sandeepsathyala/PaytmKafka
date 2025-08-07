package com.example.PaytmKafka.service;

import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import com.example.PaytmKafka.entity.BillPayment;
import com.example.PaytmKafka.repository.BillPaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillPaymentService {

    @Autowired
    private BillPaymentRepository billPaymentRepository;

//    public void handleBillPayment(BillPaymentRequestDto dto) {
//        System.out.println("Processing Bill Payment for: " + dto.getCustomerId());
//
//        if (dto.getAmount() > 0) {
//            System.out.println(dto.getBillType() + " bill of ₹" + dto.getAmount() + " paid successfully.");
//        } else {
//            System.out.println("Bill payment failed due to invalid amount.");
//        }
//    }

    public void handleBillPayment(BillPaymentRequestDto dto) {
        BillPayment payment = new BillPayment();
        payment.setBillNumber(dto.getBillNumber());
        payment.setBillType(dto.getBillType());
        payment.setAmount(dto.getAmount());
        payment.setStatus("SUCCESS");

        billPaymentRepository.save(payment);
    }
    public List<BillPayment> getAllBills() {
        return billPaymentRepository.findAll();
    }
}
