package com.vynse.chatapp.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessageDto {

    private String chatRoomId;
    private UserDto userDto;
    private String content;
    private String createdAt;
    private String createdBy;

    //this is a custom variable for FE to indicates sender / receiver according to User entity
    //the value shoudl be ("me" / "them")
    private String sender;

}
