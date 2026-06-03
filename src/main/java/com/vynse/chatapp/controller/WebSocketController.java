package com.vynse.chatapp.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vynse.chatapp.constant.ErrorMessageConstant;
import com.vynse.chatapp.dto.ChatMessageDto;
import com.vynse.chatapp.exception.BaseException;
import com.vynse.chatapp.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class WebSocketController {

    private final MessageService messageService;
    private final ObjectMapper objectMapper;

    @MessageMapping("/chats")
    public ChatMessageDto sendMessage(ChatMessageDto message) throws BaseException{
        try {
            log.info("[SEND MESSAGE TRIGGERED]: {}", objectMapper.writeValueAsString(message));
            messageService.processMessages(message);
        } catch (JsonProcessingException e) {
            log.error(e.getMessage());
            throw new BaseException(ErrorMessageConstant.GENERAL_ERROR);
        }
        return message;
    }

}
