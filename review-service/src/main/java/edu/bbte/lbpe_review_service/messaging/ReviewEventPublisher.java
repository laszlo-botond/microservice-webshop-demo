package edu.bbte.lbpe_review_service.messaging;

import edu.bbte.lbpe_review_service.events.ReviewCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReviewEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public ReviewEventPublisher(
            RabbitTemplate rabbitTemplate
    ) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishReviewCreated(
            ReviewCreatedEvent event
    ) {

        rabbitTemplate.convertAndSend(
                "review.created.queue",
                event
        );
        log.info("[Messaging] PUBLISHED: Review Created Event - {}", event);
    }
}
