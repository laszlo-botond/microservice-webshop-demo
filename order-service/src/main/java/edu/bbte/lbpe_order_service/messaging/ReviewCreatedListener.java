package edu.bbte.lbpe_order_service.messaging;

import edu.bbte.lbpe_order_service.events.ReviewCreatedEvent;
import edu.bbte.lbpe_order_service.events.ReviewValidationResultEvent;
import edu.bbte.lbpe_order_service.repo.OrderRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ReviewCreatedListener {

    private final OrderRepository repository;

    private final ReviewValidationResultPublisher publisher;

    public ReviewCreatedListener(
            OrderRepository repository,

            ReviewValidationResultPublisher publisher
    ) {

        this.repository = repository;
        this.publisher = publisher;
    }

    @RabbitListener(
            queues = "review.created.queue"
    )
    public void handle(
            ReviewCreatedEvent event
    ) {

        boolean approved =
                repository
                        .existsByProductAndStatus(
                                event.product(),
                                "CONFIRMED"
                        );

        publisher.publishReviewValidationResult(
                new ReviewValidationResultEvent(
                        event.reviewId(),
                        approved
                )
        );
    }
}
