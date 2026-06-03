package com.vynse.chatapp.repository;

import com.vynse.chatapp.entity.ChatRoom;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ChatRepository extends JpaRepository<ChatRoom, UUID> {

    List<ChatRoom> findAllByChatMembersUserId(UUID userId);

    Optional<ChatRoom> findTop1ByChatMembersUserIdAndIsGroupIsFalse(UUID userId);

}
