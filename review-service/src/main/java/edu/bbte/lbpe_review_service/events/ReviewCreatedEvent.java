package edu.bbte.lbpe_review_service.events;

public record ReviewCreatedEvent(
        Long reviewId,
        String product
) {
}