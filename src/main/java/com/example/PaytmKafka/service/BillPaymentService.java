package com.example.PaytmKafka.service;

import com.example.PaytmKafka.dto.BillPaymentRequestDto;
import org.springframework.stereotype.Service;

@Service
public class BillPaymentService {

    public void handleBillPayment(BillPaymentRequestDto dto){
        System.out.println("Processing Bill Payment for : " + dto.getCustomerId());

        if(dto.getAmount() > 0){
            System.out.println(dto.getBillType() + " bill for " + dto.getAmount() + " paid successfully");
        } else {
            System.out.println("bill payment faild due to invalid amount");
        }
    }
}
