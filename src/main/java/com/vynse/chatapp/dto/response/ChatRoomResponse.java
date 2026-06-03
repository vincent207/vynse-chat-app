package com.vynse.chatapp.dto.response;

import com.vynse.chatapp.dto.ChatMessageDto;
import com.vynse.chatapp.dto.UserDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatRoomResponse {

    private UUID chatId;
    private String name;
    private Boolean isGroup;
    private Set<UserDto> members;
    private List<ChatMessageDto> messages;

}
