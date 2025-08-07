package com.example.PaytmKafka.dto;


public class BookingRequestDto {
    private String userName;
    private String travelFrom;
    private String travelTo;
    private String travelDate;
    private double amount;
    private int seats;

    public BookingRequestDto() {
    }

    public BookingRequestDto(String userName, String travelFrom, String travelTo, String travelDate, double amount, int seats) {
        this.userName = userName;
        this.travelFrom = travelFrom;
        this.travelTo = travelTo;
        this.travelDate = travelDate;
        this.amount = amount;
        this.seats = seats;
    }

    // Getters and setters

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getTravelFrom() {
        return travelFrom;
    }

    public void setTravelFrom(String travelFrom) {
        this.travelFrom = travelFrom;
    }

    public String getTravelTo() {
        return travelTo;
    }

    public void setTravelTo(String travelTo) {
        this.travelTo = travelTo;
    }

    public String getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(String travelDate) {
        this.travelDate = travelDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }
}