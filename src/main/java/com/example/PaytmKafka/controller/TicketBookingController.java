package com.example.PaytmKafka.controller;

import com.example.PaytmKafka.dto.BookingRequestDto;
import com.example.PaytmKafka.service.TicketBookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/ticket")
public class TicketBookingController {

    @Autowired
    private TicketBookingService bookingService;

    @PostMapping
    public ResponseEntity<String> bookTicket(@Valid @RequestBody BookingRequestDto dto) {
        bookingService.handleBooking(dto);
        return ResponseEntity.ok("Ticket booking request sent to Kafka");
    }
}
