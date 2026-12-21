package edu.itc.library.payment;

public record PaymentEvent(String ref, PaymentStatus status) { }
