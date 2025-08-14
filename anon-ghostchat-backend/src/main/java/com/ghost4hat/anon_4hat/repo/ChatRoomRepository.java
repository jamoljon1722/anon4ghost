package com.ghost4hat.anon_4hat.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ghost4hat.anon_4hat.entity.ChatRoom;
import com.ghost4hat.anon_4hat.entity.User;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    Optional<ChatRoom> findByCode(String code);
    List<ChatRoom> findAllByOwner(User owner);
}
