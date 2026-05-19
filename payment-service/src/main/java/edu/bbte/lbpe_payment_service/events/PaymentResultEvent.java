package edu.bbte.lbpe_payment_service.events;

public record PaymentResultEvent(Long orderId, boolean success) {}
