package com.example.PaytmKafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(topics = "notification-topic", groupId = "paytm-group")
    public void listenNotification(String message){
        System.out.println("Notification Received : " + message);
    }
}
