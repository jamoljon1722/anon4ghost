package com.ghost4hat.anon_4hat.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ghost4hat.anon_4hat.dto.ChatCodeResponse;
import com.ghost4hat.anon_4hat.dto.GetChatCodes;
import com.ghost4hat.anon_4hat.entity.ChatRoom;
import com.ghost4hat.anon_4hat.service.ChatService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/unknown")
public class UserController {
    private final ChatService chatService;

    @PostMapping("/generate-chat")
    public ResponseEntity<ChatCodeResponse> generateChat() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        ChatCodeResponse chatCodeResponse = chatService.createChat(username);
        return ResponseEntity.ok().body(chatCodeResponse);
    }

    @GetMapping("/chat-codes")
    public ResponseEntity<List<GetChatCodes>> getChats() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok().body(chatService.getChatCodes(username));
    }
}
