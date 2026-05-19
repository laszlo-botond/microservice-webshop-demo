package edu.bbte.lbpe_order_service.events;

public record OrderCreatedEvent(Long orderId, int amount) {}
