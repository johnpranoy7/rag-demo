package com.vfu.ragdemo.controller;

import com.vfu.ragdemo.service.ChatService;
import com.vfu.ragdemo.dto.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/api")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/chat")
    public ChatResponse ask(@RequestBody ChatRequest request) {
        return chatService.chat(request);
    }
}

