package com.vynse.chatapp.repository;

import com.vynse.chatapp.entity.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, UUID> {

    List<ChatMessage> findAllByChatRoomIdOrderByCreatedAt(UUID chatRoomId);

}
