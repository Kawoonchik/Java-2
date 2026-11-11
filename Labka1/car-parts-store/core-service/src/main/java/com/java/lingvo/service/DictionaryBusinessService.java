package com.java.lingvo.service;

import com.java.lingvo.common.event.WordAddedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class DictionaryBusinessService {

    private final ApplicationEventPublisher applicationEventPublisher;

    @Transactional
    public void addWord(Long userId, String word, boolean simulateError) {
        log.info("Зберігаємо слово '{}' в БД для юзера {}", word, userId);


        WordAddedEvent event = new WordAddedEvent(
                UUID.randomUUID(),
                Instant.now(),
                userId,
                100L
        );


        applicationEventPublisher.publishEvent(event);


        if (simulateError) {
            log.error("Сталася помилка! Транзакція відкочується (rollback)!");
            throw new RuntimeException("Симуляція падіння БД при збереженні слова");
        }

        log.info("Слово успішно збережено, транзакція завершується.");
    }
}