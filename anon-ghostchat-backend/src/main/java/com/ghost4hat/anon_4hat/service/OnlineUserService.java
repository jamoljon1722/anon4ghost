package com.ghost4hat.anon_4hat.service;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.ghost4hat.anon_4hat.service.logic.OnlineUserStore;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OnlineUserService {
    private final OnlineUserStore onlineUserStore;

    public void addUser(String chatCode, String username) {
        onlineUserStore.addUserToRoom(chatCode, username);
    }

    public void removeUser(String chatCode, String username) {
        onlineUserStore.removeUserFromRoom(chatCode, username);
    }

    public Set<String> getOnlineUsers(String chatCode) {
      return  onlineUserStore.getOnlineUsers(chatCode);
    }
}
