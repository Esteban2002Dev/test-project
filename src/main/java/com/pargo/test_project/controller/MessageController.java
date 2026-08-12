package com.pargo.test_project.controller;

// Importamos la entidad Message para poder usarla en el controlador
import com.pargo.test_project.entity.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {
    private List<Message> messages = new ArrayList<>();

    public MessageController() {
        messages.add(new Message(1, "Bienvenido!"));
        messages.add(new Message(2, "Siguiendo tuto de la tecnologia avanza!"));
        messages.add(new Message(3, "Aprendiendo Spring Boot!"));
    }

    @GetMapping
    public List<Message> getAllMessages() {
        return messages;
    }

    @GetMapping("/{messageId}")
    public Message getMessageById(
        @PathVariable int messageId
    ) {
        Optional<Message> message = messages.stream()
            .filter(m -> m.getId() == messageId)
            .findFirst();
        return message.orElse(null);
    }

    @PostMapping
    public Message createMessage(@RequestBody Message message) {
        messages.add(message);
        return message;
    }

    @DeleteMapping("/{messageId}")
    public void deleteMessage(
        @PathVariable int messageId
    ) {
        messages.removeIf(m -> m.getId() == messageId);
    }
}
