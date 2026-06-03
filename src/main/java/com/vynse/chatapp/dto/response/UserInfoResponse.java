package com.vynse.chatapp.dto.response;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserInfoResponse {

    private UUID userId;
    private String username;
    private String firstName;
    private String lastName;

}
