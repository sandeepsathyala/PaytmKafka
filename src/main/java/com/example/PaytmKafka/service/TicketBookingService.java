package com.example.PaytmKafka.service;

import com.example.PaytmKafka.dto.BookingRequestDto;
import com.example.PaytmKafka.entity.BillPayment;
import com.example.PaytmKafka.entity.TicketBooking;
import com.example.PaytmKafka.repository.TicketBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketBookingService {

    @Autowired
    private TicketBookingRepository ticketBookingRepository;
//    public void handleBooking(BookingRequestDto dto) {
//        System.out.println("Processing Ticket Booking for: " + dto.getUserName());
//
//        if (dto.getSeats() > 0 && dto.getTravelFrom() != null && dto.getTravelTo() != null) {
//            System.out.println(dto.getSeats() + " ticket(s) booked from " + dto.getTravelFrom() + " to " + dto.getTravelTo() + ".");
//        } else {
//            System.out.println("Ticket booking failed due to incomplete information.");
//        }
//    }

    public void handleBooking(BookingRequestDto dto) {
        TicketBooking ticket = new TicketBooking();
        ticket.setTravelFrom(dto.getTravelFrom());
        ticket.setTravelTo(dto.getTravelTo());
        ticket.setUserName(dto.getUserName());
        ticket.setAmount(dto.getAmount());
        ticket.setStatus("CONFIRMED");

        ticketBookingRepository.save(ticket);
    }

    public List<TicketBooking> getAllBills() {
        return ticketBookingRepository.findAll();
    }
}
