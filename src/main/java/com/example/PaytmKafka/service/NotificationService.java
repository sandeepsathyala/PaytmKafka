package com.example.PaytmKafka.service;

import com.example.PaytmKafka.entity.TransactionStatusNotification;
import com.example.PaytmKafka.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    public List<TransactionStatusNotification> getAllNotifications() {
        return notificationRepository.findAll();
    }

}
