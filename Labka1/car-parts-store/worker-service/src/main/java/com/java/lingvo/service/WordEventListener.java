package com.java.lingvo.listener;

import com.java.lingvo.common.event.WordAddedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class WordEventListener {


    private final Set<String> processedEvents = ConcurrentHashMap.newKeySet();

    @RabbitListener(queues = "word.added.queue")
    public void receiveWordAddedEvent(WordAddedEvent event) {
        log.info(" [WORKER] Отримано подію з RabbitMQ: {}", event);

        if (processedEvents.contains(event.eventId().toString())) {
            log.warn(" Подія {} вже була оброблена раніше. Ігноруємо (Ідемпотентність).", event.eventId());
            return;
        }


        log.info(" [WORKER] Плануємо Quartz-нагадування для слова {} користувача {}", event.wordId(), event.userId());


        processedEvents.add(event.eventId().toString());
    }
}