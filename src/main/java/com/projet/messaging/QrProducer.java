package com.projet.messaging;

import org.springframework.stereotype.Service;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Service
public class QrProducer {
    private final RabbitTemplate rabbitTemplate;

    public QrProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void demanderQr(Long patientId, String contenu) {
        rabbitTemplate.convertAndSend(RabbitConfig.QUEUE,
                new QrRequest(patientId, contenu));
    }
}
