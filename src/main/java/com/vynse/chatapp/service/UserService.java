package com.vynse.chatapp.service;

import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.response.UserInfoResponse;
import com.vynse.chatapp.entity.User;
import com.vynse.chatapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public BaseResponse<List<UserInfoResponse>> findUserByNameOrUsername(String searchKey) {
        final String serviceName = "[USER SERVICE]";
        log.info("{} - started find user by name or username with search key: {}", serviceName, searchKey);

        List<UserInfoResponse> users = userRepository.findUsersByNameOrUsername(searchKey).stream().map((user) ->
                UserInfoResponse.builder()
                        .userId(user.getId())
                        .username(user.getUsername())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                .build()
        ).toList();

        return BaseResponse.<List<UserInfoResponse>>builder()
                .status(200)
                .isSuccess(true)
                .payload(users)
                .errorMessage(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

}
