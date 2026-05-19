package edu.bbte.lbpe_order_service.messaging;

import edu.bbte.lbpe_order_service.events.OrderCreatedEvent;
import edu.bbte.lbpe_order_service.model.UserOrder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public OrderEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishOrderCreated(UserOrder order) {
        rabbitTemplate.convertAndSend(
                "webshop.exchange",
                "order.created",
                new OrderCreatedEvent(order.getId(), order.getAmount())
        );

        log.info("[Messaging] PUBLISHED: Order Created Event - {}", order);
    }
}
