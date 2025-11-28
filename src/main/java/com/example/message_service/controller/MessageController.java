package com.example.message_service.controller;

import com.example.message_service.service.MessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public void createMessage(@RequestBody CreateMessageRequest request) {
        messageService.createMessage(request.text());
    }

    @GetMapping
    public List<String> getMessages() {
        return messageService.getAllMessages();
    }

    public record CreateMessageRequest(String text) {}
}
