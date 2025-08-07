package com.example.PaytmKafka.producer;

import com.example.PaytmKafka.constants.KafkaConstants;
import com.example.PaytmKafka.dto.BookingRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class TicketProducer {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendTicketBookingRequest(BookingRequestDto dto) {
        kafkaTemplate.send(KafkaConstants.TOPIC_BOOKING, dto);
        System.out.println("Sent Ticket Booking Request to Kafka: " + dto);
    }
}
