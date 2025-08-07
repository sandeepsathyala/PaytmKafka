package com.example.PaytmKafka.repository;

import com.example.PaytmKafka.entity.Recharge;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RechargeRepository extends JpaRepository<Recharge, Long> {
}
