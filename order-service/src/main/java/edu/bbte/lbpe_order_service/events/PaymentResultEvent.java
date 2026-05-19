package edu.bbte.lbpe_order_service.events;

public record PaymentResultEvent(Long orderId, boolean success) {}
