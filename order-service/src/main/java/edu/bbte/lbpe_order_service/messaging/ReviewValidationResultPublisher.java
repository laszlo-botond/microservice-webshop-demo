package edu.bbte.lbpe_order_service.messaging;

import edu.bbte.lbpe_order_service.events.ReviewValidationResultEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReviewValidationResultPublisher {

    private final RabbitTemplate rabbitTemplate;

    public ReviewValidationResultPublisher(
            RabbitTemplate rabbitTemplate
    ) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishReviewValidationResult(
            ReviewValidationResultEvent event
    ) {

        rabbitTemplate.convertAndSend(
                "review.validation.result.queue",
                event
        );

        log.info("[Messaging] PUBLISHED: Review Validation Result Event - {}", event);
    }
}
