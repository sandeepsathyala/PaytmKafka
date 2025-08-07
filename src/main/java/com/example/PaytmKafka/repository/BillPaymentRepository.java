package com.example.PaytmKafka.repository;

import com.example.PaytmKafka.entity.BillPayment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillPaymentRepository extends JpaRepository<BillPayment, Long> {
}
