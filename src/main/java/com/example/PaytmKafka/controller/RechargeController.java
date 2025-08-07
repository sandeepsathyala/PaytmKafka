package com.example.PaytmKafka.controller;

import com.example.PaytmKafka.dto.RechargeRequestDTO;
import com.example.PaytmKafka.service.RechargeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/recharge")
public class RechargeController {

    @Autowired
    private RechargeService rechargeService;

    @PostMapping
    public ResponseEntity<String> recharge(@RequestBody RechargeRequestDTO dto) {
        rechargeService.handleRecharge(dto);
        return ResponseEntity.ok("Recharge request sent to Kafka");
    }
}