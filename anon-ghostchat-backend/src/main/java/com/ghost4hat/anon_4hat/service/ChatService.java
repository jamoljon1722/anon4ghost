package com.ghost4hat.anon_4hat.service;

import java.util.ArrayList;
import java.util.List;


import org.springframework.stereotype.Service;

import com.ghost4hat.anon_4hat.dto.ChatCodeResponse;
import com.ghost4hat.anon_4hat.dto.GetChatCodes;
import com.ghost4hat.anon_4hat.entity.ChatRoom;
import com.ghost4hat.anon_4hat.entity.User;
import com.ghost4hat.anon_4hat.errors.DataAlreadyExistsException;
import com.ghost4hat.anon_4hat.errors.DataNotFoundException;
import com.ghost4hat.anon_4hat.repo.ChatRoomRepository;
import com.ghost4hat.anon_4hat.repo.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ChatService {

    private final ChatRoomRepository chatRoomRepository;
    private final UserRepository userRepository;

    public GetChatCodes mapToResponse(ChatRoom chatRoom) {
        GetChatCodes getChatCodes = new GetChatCodes();
        getChatCodes.setId(chatRoom.getId());
        getChatCodes.setCode(chatRoom.getCode());
        return getChatCodes;
    }

     public ChatCodeResponse createChat(String username) {
        String code = ChatCodeGeneratorService.generateCode();
        chatRoomRepository.findByCode(code).ifPresent(exists -> {
            throw new DataAlreadyExistsException("chat already exists");
        });

        User user = userRepository.findByUsername(username)
        .orElseThrow(()-> new DataNotFoundException("User not found"));

        ChatRoom chatRoom = new ChatRoom();
        chatRoom.setCode(code);
        chatRoom.setOwner(user);
        chatRoomRepository.save(chatRoom);

        ChatCodeResponse chatCodeResponse = new ChatCodeResponse();
        chatCodeResponse.setCode(chatRoom.getCode());
        return chatCodeResponse;
    }

    public List<GetChatCodes> getChatCodes(String username) {
        User user = userRepository.findByUsername(username)
        .orElseThrow(()-> new DataNotFoundException("User not found"));
        List<ChatRoom> result = chatRoomRepository.findAllByOwner(user);
        List<GetChatCodes> listChatCodes = new ArrayList<>();
        for (ChatRoom chats: result) {
            GetChatCodes chatCodes = mapToResponse(chats);
            listChatCodes.add(chatCodes);
        }

        // System.out.println(listChatCodes.toString());
    
    
      return listChatCodes;
    }
}
