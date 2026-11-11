package com.java.lingvo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import com.java.lingvo.listener.WordEventListener;
import com.java.lingvo.common.event.WordAddedEvent;

import java.time.Instant;
import java.util.UUID;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.core.AmqpAdmin;

@ActiveProfiles("test")
@SpringBootTest
class WorkerApplicationTests {

    @MockitoBean
    private ConnectionFactory connectionFactory;

    // Вимикаємо RabbitAdmin, щоб він не намагався реєструвати черги під час тесту
    @MockitoBean
    private AmqpAdmin amqpAdmin;

    @Autowired
    private SchedulerFactoryBean quartzScheduler;

    @Test
    void contextLoads() {
        assertNotNull(quartzScheduler, "Quartz Scheduler має бути ініціалізований");
        System.out.println(" [Тест Worker-Service] Quartz успішно запущено!");
    }

    @Autowired
    private WordEventListener wordEventListener;

    @Test
    void testIdempotency() {
        // 1. Створюємо одну унікальну подію
        WordAddedEvent event = new WordAddedEvent(UUID.randomUUID(), Instant.now(), 1L, 999L);

        // 2. Імітуємо, що RabbitMQ прислав подію в ПЕРШИЙ раз
        System.out.println("--- Перший виклик ---");
        wordEventListener.receiveWordAddedEvent(event);

        // 3. Імітуємо, що RabbitMQ випадково прислав ту САМУ подію в ДРУГИЙ раз
        System.out.println("--- Другий виклик (Дублікат) ---");
        wordEventListener.receiveWordAddedEvent(event);

        // Подивись у консоль під час запуску тесту.
        // Під час другого виклику ти маєш побачити лог:
        // "⚠️ Подія ... вже була оброблена раніше. Ігноруємо"
    }
}