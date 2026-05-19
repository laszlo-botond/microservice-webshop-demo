package edu.bbte.lbpe_payment_service.messaging;

import edu.bbte.lbpe_payment_service.events.OrderCreatedEvent;
import edu.bbte.lbpe_payment_service.events.PaymentResultEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class OrderCreatedListener {

    private final RabbitTemplate rabbitTemplate;

    public OrderCreatedListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = "order.created.queue")
    public void handle(OrderCreatedEvent event) {

        log.info("[Messaging] RECEIVED: Order Created Event - {}", event);

        boolean success = Math.random() > 0.3;

        PaymentResultEvent result =
                new PaymentResultEvent(event.orderId(), success);

        rabbitTemplate.convertAndSend(
                "webshop.exchange",
                "payment.result",
                result
        );

        log.info("[Messaging] PUBLISHED: Payment Result Event - {}", result);
    }
}
