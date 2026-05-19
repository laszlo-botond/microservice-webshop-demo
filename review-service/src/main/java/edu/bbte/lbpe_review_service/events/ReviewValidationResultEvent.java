package edu.bbte.lbpe_review_service.events;

public record ReviewValidationResultEvent(
        Long reviewId,
        boolean approved
) {
}
