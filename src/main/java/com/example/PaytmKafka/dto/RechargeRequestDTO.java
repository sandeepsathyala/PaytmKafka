package com.example.PaytmKafka.dto;

public class RechargeRequestDTO {
    private String mobileNumber;
    private String operator;
    private double amount;

    public RechargeRequestDTO(){}
    public RechargeRequestDTO(String mobileNumber, String operator, double amount) {
        this.mobileNumber = mobileNumber;
        this.operator = operator;
        this.amount = amount;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
