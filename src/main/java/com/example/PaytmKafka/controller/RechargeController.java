package com.example.PaytmKafka.controller;

import com.example.PaytmKafka.dto.RechargeRequestDTO;
import com.example.PaytmKafka.entity.Recharge;
import com.example.PaytmKafka.service.RechargeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/recharge")
public class RechargeController {

    @Autowired
    private RechargeService rechargeService;

    @PostMapping
    public ResponseEntity<String> recharge(@Valid @RequestBody RechargeRequestDTO dto) {
        rechargeService.handleRecharge(dto);
        return ResponseEntity.ok("Recharge request sent to Kafka");
    }
    @GetMapping("/recharge/all")
    public ResponseEntity<List<Recharge>> getAllRecharges() {
        List<Recharge> list = rechargeService.getAllBills();
        return ResponseEntity.ok(list);
    }
    @GetMapping("/recharge/{id}")
    public ResponseEntity<Recharge> getRechargeById(@PathVariable Long id) {
        Recharge recharge = rechargeService.getRechargeById(id);
        return ResponseEntity.ok(recharge);
    }

}
