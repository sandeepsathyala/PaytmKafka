package com.example.PaytmKafka.entity;

public class TransactionStatusNotification {
    private String type; // "RECHARGE", "TICKET", "BILL"
    private Long transactionId;
    private String status;
    private String message;

    public TransactionStatusNotification() {}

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
