package com.example.PaytmKafka.dto;

public class BookingResponseDto {
    private String status;
    private String bookingId;

    public BookingResponseDto() {}

    public BookingResponseDto(String status, String bookingId) {
        this.status = status;
        this.bookingId = bookingId;
    }

    // Getters and setters

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }
}