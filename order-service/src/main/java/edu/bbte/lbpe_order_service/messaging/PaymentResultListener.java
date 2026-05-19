package edu.bbte.lbpe_order_service.messaging;

import edu.bbte.lbpe_order_service.repo.OrderRepository;
import edu.bbte.lbpe_order_service.events.PaymentResultEvent;
import edu.bbte.lbpe_order_service.model.UserOrder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PaymentResultListener {

    private final OrderRepository repo;

    public PaymentResultListener(OrderRepository repo) {
        this.repo = repo;
    }

    @RabbitListener(queues = "payment.result.queue")
    public void handle(PaymentResultEvent event) {

        log.info("[Messaging] RECEIVED: Payment Result Event - {}", event);

        UserOrder order = repo.findById(event.orderId()).orElseThrow();

        if (event.success()) {
            order.setStatus("CONFIRMED");
        } else {
            order.setStatus("CANCELLED");
        }

        repo.save(order);
    }
}
