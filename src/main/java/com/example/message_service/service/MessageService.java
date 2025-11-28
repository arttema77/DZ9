package com.example.message_service.service;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class MessageService {

    private final Counter messagesCreatedCounter;

    // Простое хранилище сообщений в памяти
    private final List<String> messages = new CopyOnWriteArrayList<>();

    public MessageService(MeterRegistry meterRegistry) {
        // Регистрируем счётчик messages_created_total
        this.messagesCreatedCounter = Counter.builder("messages_created_total")
                .description("Total number of created messages")
                .tag("service", "message-service")
                .register(meterRegistry);
    }

    public void createMessage(String text) {
        // "Сохраняем" сообщение (пока просто в память)
        messages.add(text);
        // Инкрементируем метрику
        messagesCreatedCounter.increment();
    }

    public List<String> getAllMessages() {
        return messages;
    }
}
