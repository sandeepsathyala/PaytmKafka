package com.example.PaytmKafka.producer;

import com.example.PaytmKafka.constants.KafkaConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationProducer {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendNotification(String message) {
        kafkaTemplate.send(KafkaConstants.TOPIC_NOTIFICATION, message);
        System.out.println("Sent Notification: " + message);
    }
}
