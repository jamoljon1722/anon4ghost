package com.ghost4hat.anon_4hat.service.logic;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class OnlineUserStore {
    private final Map<String, Set<String>> onlineUsersMap = new ConcurrentHashMap<>();

    public void addUserToRoom(String chatCode, String username) {
        onlineUsersMap
        .computeIfAbsent(chatCode, k -> ConcurrentHashMap.newKeySet())
        .add(username);
    }

    public void removeUserFromRoom(String chatCode, String username) {
        Set<String> users = onlineUsersMap.get(chatCode);

        if(users != null) {
            users.remove(username);

            if (users.isEmpty()) {
                onlineUsersMap.remove(chatCode);
            }
        }
    }

    public Set<String> getOnlineUsers(String chatCode) {
        return onlineUsersMap.getOrDefault(chatCode, Collections.emptySet());
    }
}
