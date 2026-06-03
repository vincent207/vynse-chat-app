package com.vynse.chatapp.service;

import com.vynse.chatapp.constant.GeneralConstant;
import com.vynse.chatapp.dto.ChatMessageDto;
import com.vynse.chatapp.dto.ChatRoomDto;
import com.vynse.chatapp.entity.ChatMessage;
import com.vynse.chatapp.entity.ChatRoom;
import com.vynse.chatapp.entity.User;
import com.vynse.chatapp.repository.ChatMessageRepository;
import com.vynse.chatapp.repository.ChatRepository;
import com.vynse.chatapp.repository.UserRepository;
import com.vynse.chatapp.util.CacheUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class MessageService {

    private final String WEBSOCKET_DESTINATION = "/topic/messages";

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatMessageRepository chatMessageRepository;
    private final ChatRepository chatRepository;

    private final CacheUtil cacheUtil;
    private final UserRepository userRepository;

    public void processMessages(ChatMessageDto messageDto) {
        final String serviceName = "[MESSAGE SVC - PROCESS MESSAGE]";
        log.info("{} - started", serviceName);

        ChatRoom chatRoom = chatRepository.findById(UUID.fromString(messageDto.getChatRoomId())).orElseThrow();
        User user = userRepository.findById(messageDto.getUserDto().getUserId()).orElseThrow();

        ChatMessage chatMessage = ChatMessage.builder()
                .chatRoom(chatRoom)
                .user(user)
                .content(messageDto.getContent())
                .build();
        chatMessageRepository.saveAndFlush(chatMessage);
        messagingTemplate.convertAndSend("/topic/messages", messageDto);
    }

}
