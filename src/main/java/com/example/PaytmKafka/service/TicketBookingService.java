package com.example.PaytmKafka.service;

import com.example.PaytmKafka.dto.BookingRequestDto;
import org.springframework.stereotype.Service;

@Service
public class TicketBookingService {

    public void handleBooking(BookingRequestDto dto){
        System.out.println("Processing Ticket Booking for : " + dto.getUserName());

        if (dto.getSeats() > 0 && dto.getTravelFrom() != null && dto.getTravelTo() != null){
            System.out.println(dto.getSeats() + "tickets booked from  " + dto.getTravelFrom() + " to " + dto.getTravelTo());
        } else {
            System.out.println(" Ticket booking failed due to incomplete information ");
        }
    }
}
