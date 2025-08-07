package com.example.PaytmKafka.consumer;

import com.example.PaytmKafka.constants.KafkaConstants;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationConsumer {

    @KafkaListener(topics = KafkaConstants.TOPIC_NOTIFICATION, groupId = KafkaConstants.GROUP_ID_NOTIFICATION)
    public void listenNotification(String message) {
        System.out.println("Notification Received: " + message);
    }
}
