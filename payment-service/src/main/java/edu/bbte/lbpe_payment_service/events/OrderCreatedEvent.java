package edu.bbte.lbpe_payment_service.events;

public record OrderCreatedEvent(Long orderId, int amount) {}
