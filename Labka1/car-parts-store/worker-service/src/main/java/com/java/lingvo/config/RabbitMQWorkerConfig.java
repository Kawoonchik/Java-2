package com.java.lingvo.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQWorkerConfig {
    public static final String QUEUE_NAME = "word.added.queue";
    public static final String EXCHANGE_NAME = "dictionary.exchange";

    @Bean
    public Queue wordAddedQueue() {
        return new Queue(QUEUE_NAME, true);
    }

    @Bean
    public TopicExchange dictionaryExchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Binding binding(Queue wordAddedQueue, TopicExchange dictionaryExchange) {

        return BindingBuilder.bind(wordAddedQueue).to(dictionaryExchange).with("word.added");
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}