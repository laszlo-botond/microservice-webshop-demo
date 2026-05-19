package edu.bbte.lbpe_order_service.events;

public record ReviewValidationResultEvent(

        Long reviewId,

        boolean approved

) {
}
