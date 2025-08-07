package com.example.PaytmKafka.repository;

import com.example.PaytmKafka.entity.TransactionStatusNotification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<TransactionStatusNotification, Long> {
}

