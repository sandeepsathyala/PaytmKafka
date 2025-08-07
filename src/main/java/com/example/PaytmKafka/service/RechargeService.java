package com.example.PaytmKafka.service;

import com.example.PaytmKafka.dto.RechargeRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class RechargeService {

    public void handleRecharge(RechargeRequestDTO dto){
        System.out.println("Processing Recharge for : " + dto.getMobileNumber());

        if(dto.getAmount()>0){
            System.out.println("Recharge successful : " + dto.getAmount() + " for " + dto.getOperator());
        } else {
            System.out.println("Recharge failed due to invalid amount .");
        }
    }
}
