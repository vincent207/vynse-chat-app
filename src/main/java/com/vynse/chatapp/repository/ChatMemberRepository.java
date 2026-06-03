package com.vynse.chatapp.repository;

import com.vynse.chatapp.entity.ChatMember;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ChatMemberRepository extends JpaRepository<ChatMember, UUID> {
}
