package com.ghost4hat.anon_4hat.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.ghost4hat.anon_4hat.dto.ChatMessage;
import com.ghost4hat.anon_4hat.service.OnlineUserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatSocketController {

    private final SimpMessagingTemplate messagingTemplate;
    private final OnlineUserService onlineUserService;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessage chatMessage) {
        messagingTemplate.convertAndSend("/topic/chat/" + chatMessage.getChatCode(), chatMessage);
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload ChatMessage chatMessage) {
   
        onlineUserService.addUser(chatMessage.getChatCode(), chatMessage.getSender());

      
        chatMessage.setMessageType(ChatMessage.MessageType.JOIN);
        messagingTemplate.convertAndSend("/topic/chat/" + chatMessage.getChatCode(), chatMessage);

        messagingTemplate.convertAndSend(
                "/topic/chat/" + chatMessage.getChatCode() + "/users",
                onlineUserService.getOnlineUsers(chatMessage.getChatCode())
        );
    }

    @MessageMapping("/chat.removeUser")
    public void removeUser(@Payload ChatMessage chatMessage) {
     
        onlineUserService.removeUser(chatMessage.getChatCode(), chatMessage.getSender());

        
        chatMessage.setMessageType(ChatMessage.MessageType.LEAVE);
        messagingTemplate.convertAndSend("/topic/chat/" + chatMessage.getChatCode(), chatMessage);

    
        messagingTemplate.convertAndSend(
                "/topic/chat/" + chatMessage.getChatCode() + "/users",
                onlineUserService.getOnlineUsers(chatMessage.getChatCode())
        );
    }
}
