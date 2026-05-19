package edu.bbte.lbpe_order_service.events;

public record ReviewCreatedEvent(

        Long reviewId,

        String product

) {
}
