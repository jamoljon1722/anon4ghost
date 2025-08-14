package com.ghost4hat.anon_4hat.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    private String sender;
    private String content;
    private String chatCode;
    private MessageType messageType;

    public enum MessageType {
        CHAT, JOIN, LEAVE
    }
}
