package com.example.PaytmKafka.constants;

public class KafkaConstants {

    // Kafka Topics
    public static final String TOPIC_RECHARGE = "recharge-topic";
    public static final String TOPIC_BOOKING = "booking-topic";
    public static final String TOPIC_BILL_PAYMENT = "bill-payment-topic";
    public static final String TOPIC_NOTIFICATION = "notification-topic";

    // Kafka Group IDs
    public static final String GROUP_ID_RECHARGE = "recharge-group";
    public static final String GROUP_ID_BOOKING = "booking-group";
    public static final String GROUP_ID_BILL_PAYMENT = "bill-payment-group";
    public static final String GROUP_ID_NOTIFICATION = "notification-group";

    private KafkaConstants() {
        // Prevent instantiation
    }
}
