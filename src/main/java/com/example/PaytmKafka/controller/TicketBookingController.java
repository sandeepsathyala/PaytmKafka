package com.example.PaytmKafka.controller;

import com.example.PaytmKafka.dto.BookingRequestDto;
import com.example.PaytmKafka.entity.TicketBooking;
import com.example.PaytmKafka.service.TicketBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ticket")
public class TicketBookingController {

    @Autowired
    private TicketBookingService bookingService;

    @PostMapping
    public ResponseEntity<String> bookTicket(@RequestBody BookingRequestDto dto) {
        bookingService.handleBooking(dto);
        return ResponseEntity.ok("Ticket booking request sent to Kafka");
    }
}
