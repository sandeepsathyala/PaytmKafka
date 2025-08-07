package com.example.PaytmKafka.service;

import com.example.PaytmKafka.dto.RechargeRequestDTO;
import com.example.PaytmKafka.entity.BillPayment;
import com.example.PaytmKafka.entity.Recharge;
import com.example.PaytmKafka.repository.RechargeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RechargeService {

    @Autowired
    private RechargeRepository rechargeRepository;

//    public void handleRecharge(RechargeRequestDTO dto) {
//        System.out.println("Processing Recharge for: " + dto.getMobileNumber());
//
//        if (dto.getAmount() > 0) {
//            System.out.println("Recharge successful: ₹" + dto.getAmount() + " for " + dto.getOperator());
//        } else {
//            System.out.println("Recharge failed due to invalid amount.");
//        }
//    }

    public void handleRecharge(RechargeRequestDTO dto) {
        Recharge recharge = new Recharge();
        recharge.setMobileNumber(dto.getMobileNumber());
        recharge.setOperator(dto.getOperator());
        recharge.setAmount(dto.getAmount());
        recharge.setStatus("SUCCESS");

        rechargeRepository.save(recharge);
    }
    public List<Recharge> getAllBills() {
        return rechargeRepository.findAll();
    }

    public Recharge getRechargeById(Long id) {
        return rechargeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recharge not found with id: " + id));
    }

}
