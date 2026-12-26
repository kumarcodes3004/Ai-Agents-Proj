package com.example.AI_Agents_Proj.controller;


import com.example.AI_Agents_Proj.ChatService;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")

public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public String chat( @RequestBody String message) {
        return chatService.chat(message);
    }
}
