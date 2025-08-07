package com.example.PaytmKafka.dto;

public class BillPaymentResponseDto {
    private String status;
    private String paymentId;

    public BillPaymentResponseDto() {}

    public BillPaymentResponseDto(String status, String paymentId) {
        this.status = status;
        this.paymentId = paymentId;
    }

    // Getters and setters

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }
}