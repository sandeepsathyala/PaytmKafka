package com.example.PaytmKafka.consumer;

import com.example.PaytmKafka.constants.KafkaConstants;
import com.example.PaytmKafka.dto.BookingRequestDto;
import com.example.PaytmKafka.service.TicketBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class TicketConsumer {

    @Autowired
    private TicketBookingService ticketBookingService;

    @KafkaListener(topics = KafkaConstants.TOPIC_BOOKING, groupId = KafkaConstants.GROUP_ID_BOOKING)
    public void listenTicketBooking(BookingRequestDto dto) {
        System.out.println("Received Ticket Booking Request: " + dto);
        ticketBookingService.handleBooking(dto);
    }
}
