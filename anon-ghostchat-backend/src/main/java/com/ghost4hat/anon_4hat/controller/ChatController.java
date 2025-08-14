package com.ghost4hat.anon_4hat.controller;

import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ghost4hat.anon_4hat.dto.ChatJoinRequest;
import com.ghost4hat.anon_4hat.entity.ChatRoom;
import com.ghost4hat.anon_4hat.entity.User;
import com.ghost4hat.anon_4hat.errors.DataNotFoundException;
import com.ghost4hat.anon_4hat.repo.ChatRoomRepository;
import com.ghost4hat.anon_4hat.repo.UserRepository;
import com.ghost4hat.anon_4hat.service.OnlineUserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/chat")
public class ChatController {
    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;
    private final OnlineUserService onlineUserService;
    
    @PostMapping("/join")
    private ResponseEntity<?> joinToChat(@RequestBody ChatJoinRequest chatJoinRequest) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
        .orElseThrow(()-> new DataNotFoundException("User not found"));
        
        ChatRoom chatRoom = chatRoomRepository.findByCode(chatJoinRequest.getCode())
        .orElseThrow(()-> new DataNotFoundException("Chat not found"));
        onlineUserService.addUser(chatRoom.getCode(), user.getUsername());
        
        return ResponseEntity.ok(user.getUsername() +" Successfully joined to chat");
    }

    @GetMapping("/{code}/online-users")
    public ResponseEntity<?> getOnlineUsers(@PathVariable String code) {
        Set<String> OnlineUsers = onlineUserService.getOnlineUsers(code);
        return ResponseEntity.ok(OnlineUsers);
    }
}
