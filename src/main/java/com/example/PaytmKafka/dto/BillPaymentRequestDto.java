package com.example.PaytmKafka.dto;

public class BillPaymentRequestDto {
    private String customerName;
    private String billType;
    private String billNumber;
    private double amount;
    private Long customerId;

    public BillPaymentRequestDto() {}

    public BillPaymentRequestDto(String customerName, String billType, String billNumber, double amount, Long customerId) {
        this.customerName = customerName;
        this.billType = billType;
        this.billNumber = billNumber;
        this.amount = amount;
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}
