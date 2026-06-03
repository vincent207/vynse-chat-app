package com.vynse.chatapp.service;

import com.vynse.chatapp.constant.Role;
import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.ChatMessageDto;
import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.dto.UserDto;
import com.vynse.chatapp.dto.response.ChatRoomResponse;
import com.vynse.chatapp.entity.ChatMember;
import com.vynse.chatapp.entity.ChatRoom;
import com.vynse.chatapp.entity.User;
import com.vynse.chatapp.repository.ChatMemberRepository;
import com.vynse.chatapp.repository.ChatMessageRepository;
import com.vynse.chatapp.repository.ChatRepository;
import com.vynse.chatapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatService {

    private final ChatRepository chatRepository;
    private final UserRepository userRepository;
    private final ChatMemberRepository chatMemberRepository;
    private final ChatMessageRepository chatMessageRepository;

    public BaseResponse<List<ChatRoomResponse>> fetchAllChats(UUID userId) {
        log.info("[CHAT SERVICE] - fetch chats by requested user id: {}", userId);
        List<ChatRoomResponse> chatRooms = chatRepository.findAllByChatMembersUserId(userId).stream().map((chatRoom) -> ChatRoomResponse.builder()
                .chatId(chatRoom.getId())
                .name(chatRoom.getName())
                .isGroup(chatRoom.getIsGroup())
                .members(chatRoom.getChatMembers().stream().map((member) -> UserDto.builder()
                        .userId(member.getUser().getId())
                        .username(member.getUser().getUsername())
                        .firstName(member.getUser().getFirstName())
                        .lastName(member.getUser().getLastName())
                        .build()).collect(Collectors.toSet()))
                .messages(chatRoom.getChatMessages().stream().map((message) -> ChatMessageDto.builder()
                        .userDto(UserDto.builder()
                                .userId(message.getUser().getId())
                                .username(message.getUser().getUsername())
                                .firstName(message.getUser().getFirstName())
                                .lastName(message.getUser().getLastName())
                                .build())
                        .content(message.getContent())
                        .sender(message.getUser().getId().equals(userId) ? "me" : "them")
                        .createdAt(message.getCreatedAt().toString())
                        .createdBy(message.getCreatedBy())
                        .build()).toList())
                .build()).toList();
        return BaseResponse.<List<ChatRoomResponse>>builder()
                .isSuccess(true)
                .errorMessage(null)
                .payload(chatRooms)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public BaseResponse<ChatRoom> findOrCreateChatRoom(UUID searchUserId, CustomUserDetails userDetails) {
        final String serviceName = "[CHAT SERVICE]";
        log.info("{} - find or create chat room by user id", serviceName);
        LocalDateTime timestamp = LocalDateTime.now();
        BaseResponse<ChatRoom> response = BaseResponse.<ChatRoom>builder()
                .status(200)
                .errorMessage(null)
                .isSuccess(true)
                .timestamp(timestamp)
                .build();
        ChatRoom chatRoom = chatRepository.findTop1ByChatMembersUserIdAndIsGroupIsFalse(searchUserId).orElse(null);
        if(Objects.isNull(chatRoom)) {
            log.info("{} - chat room not found creating a new one", serviceName);
            User user = userRepository.findById(searchUserId).orElseThrow();

            chatRoom = ChatRoom.builder()
                    .name(user.getFirstName() + " " + user.getLastName())
                    .isGroup(false)
                    .build();
            //reassign and save the chat room
            chatRoom = chatRepository.saveAndFlush(chatRoom);

            //initiate first two chat members
            ChatMember member1 = ChatMember.builder()
                    .role(Role.MEMBER)
                    .user(user)
                    .chatRoom(chatRoom)
                    .build();
            ChatMember member2 = ChatMember.builder()
                    .role(Role.MEMBER)
                    .user(User.builder()
                            .id(userDetails.getUserId())
                            .build())
                    .chatRoom(chatRoom)
                    .build();
            chatMemberRepository.saveAllAndFlush(List.of(member1, member2));
        }
        response.setPayload(chatRoom);
        return response;
    }

    public BaseResponse<List<ChatMessageDto>> fetchAllChatMessages(UUID chatId, CustomUserDetails userDetails) {
        final String serviceName = "[FETCH ALL CHAT MESSAGES]";
        log.info("{} - started for chat room id: {}", serviceName, chatId.toString());
        List<ChatMessageDto> chatMessages = chatMessageRepository.findAllByChatRoomIdOrderByCreatedAt(chatId).stream().map((message) -> ChatMessageDto.builder()
                .content(message.getContent())
                .userDto(UserDto.builder()
                        .username(message.getUser().getUsername())
                        .firstName(message.getUser().getFirstName())
                        .lastName(message.getUser().getLastName())
                        .build())
                .createdBy(message.getCreatedBy())
                .build()).toList();
        return BaseResponse.<List<ChatMessageDto>>builder()
                .status(200)
                .isSuccess(true)
                .errorMessage(null)
                .payload(chatMessages)
                .timestamp(LocalDateTime.now())
                .build();
    }

}
