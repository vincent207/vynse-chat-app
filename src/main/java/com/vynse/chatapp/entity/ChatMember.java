package com.vynse.chatapp.entity;

import com.vynse.chatapp.constant.Role;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "chat_members")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class ChatMember extends BaseEntity {

    @ManyToOne
    private ChatRoom chatRoom;

    @ManyToOne
    private User user;

    @Enumerated(EnumType.STRING)
    private Role role;

}
