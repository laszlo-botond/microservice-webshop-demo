package edu.bbte.lbpe_order_service.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(
            ConnectionFactory connectionFactory,
            Jackson2JsonMessageConverter converter
    ) {

        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);

        return template;
    }

    @Bean
    public Queue orderQueue() {
        return new Queue("order.created.queue");
    }

    @Bean
    public Queue paymentQueue() {
        return new Queue("payment.result.queue");
    }

    @Bean
    public Queue reviewCreatedQueue() {
        return new Queue("review.created.queue");
    }

    @Bean
    public Queue reviewValidationResultQueue() {
        return new Queue("review.validation.result.queue");
    }

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange("webshop.exchange");
    }

    @Bean
    public Binding paymentBinding() {
        return BindingBuilder
                .bind(paymentQueue())
                .to(exchange())
                .with("payment.result");
    }

    @Bean
    public Binding orderBinding() {
        return BindingBuilder
                .bind(orderQueue())
                .to(exchange())
                .with("order.created");
    }

    @Bean
    public Binding reviewCreatedBinding() {
        return BindingBuilder
                .bind(reviewCreatedQueue())
                .to(exchange())
                .with("review.created");
    }

    @Bean
    public Binding reviewValidationResultBinding() {
        return BindingBuilder
                .bind(reviewValidationResultQueue())
                .to(exchange())
                .with("review.validation.result");
    }
}
