package com.vynse.chatapp.controller;

import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.ChatMessageDto;
import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.dto.response.ChatRoomResponse;
import com.vynse.chatapp.entity.ChatRoom;
import com.vynse.chatapp.service.ChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
@Slf4j
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping("/fetch-all")
    public ResponseEntity<BaseResponse<List<ChatRoomResponse>>> fetchAllChats(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(chatService.fetchAllChats(userDetails.getUserId()));
    }

    @PostMapping("/find-or-create")
    public ResponseEntity<BaseResponse<ChatRoom>> findOrCreateChatRoom(@RequestBody HashMap<String, Object> request, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(chatService.findOrCreateChatRoom(UUID.fromString((String) request.get("userId")), userDetails));
    }

    @PostMapping("/messages/all")
    public ResponseEntity<BaseResponse<List<ChatMessageDto>>> fetchAllChatMessages(@RequestBody HashMap<String, Object> request, @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(chatService.fetchAllChatMessages(UUID.fromString((String) request.get("chatId")), userDetails));
    }
}
