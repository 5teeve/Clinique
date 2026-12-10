package com.projet.messaging;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.CachingConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.core.env.Environment;

@Configuration
public class RabbitConfig {
    public static final String QUEUE = "qr.generate";
    public static final String PHP_STRING = "http://localhost:8000/patient/";

    @Bean
    public Queue qrQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public CachingConnectionFactory rabbitConnectionFactory(Environment environment) {
        CachingConnectionFactory connectionFactory =
                new CachingConnectionFactory(environment.getProperty("spring.rabbitmq.host", "localhost"));
        connectionFactory.setPort(environment.getProperty("spring.rabbitmq.port", Integer.class, 5672));
        connectionFactory.setUsername(environment.getProperty("spring.rabbitmq.username", "guest"));
        connectionFactory.setPassword(environment.getProperty("spring.rabbitmq.password", "guest"));
        return connectionFactory;
    }

    @Bean
    public RabbitTemplate rabbitTemplate(
            CachingConnectionFactory rabbitConnectionFactory,
            Jackson2JsonMessageConverter messageConverter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(rabbitConnectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter);
        return rabbitTemplate;
    }

    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
