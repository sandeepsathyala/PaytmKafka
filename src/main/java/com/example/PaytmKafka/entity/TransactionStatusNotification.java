package com.example.PaytmKafka.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "transaction_status_notification")
public class TransactionStatusNotification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;
    private String type; // "RECHARGE", "TICKET", "BILL"
    private String status;
    private String message;

    public TransactionStatusNotification() {}

    public TransactionStatusNotification(String type, Long transactionId, String status, String message) {
        this.type = type;
        this.transactionId = transactionId;
        this.status = status;
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
