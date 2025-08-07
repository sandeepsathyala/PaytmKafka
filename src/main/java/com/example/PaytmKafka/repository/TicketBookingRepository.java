package com.example.PaytmKafka.repository;

import com.example.PaytmKafka.entity.TicketBooking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketBookingRepository extends JpaRepository<TicketBooking, Long> {
}
