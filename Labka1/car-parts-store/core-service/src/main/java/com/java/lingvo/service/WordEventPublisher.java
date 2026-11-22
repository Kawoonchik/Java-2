package com.java.lingvo.service;

import com.java.lingvo.common.event.WordAddedEvent;
import com.java.lingvo.config.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnBean(RabbitTemplate.class)
public class WordEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleWordAddedEvent(WordAddedEvent event) {
        log.info("Транзакція успішна. Відправляємо подію WordAddedEvent у RabbitMQ: {}", event.eventId());

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.EXCHANGE_NAME,
                "word.added", // Routing key
                event
        );
    }
}