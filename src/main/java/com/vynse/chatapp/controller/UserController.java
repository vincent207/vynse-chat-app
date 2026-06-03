package com.vynse.chatapp.controller;

import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.dto.response.UserInfoResponse;
import com.vynse.chatapp.entity.User;
import com.vynse.chatapp.exception.BaseException;
import com.vynse.chatapp.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/user")
@Slf4j
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/info")
    public ResponseEntity<BaseResponse<UserInfoResponse>> userInfo(@AuthenticationPrincipal CustomUserDetails userDetails) throws Exception {
        log.info("[USER INFO] - started get user info");
        BaseResponse<UserInfoResponse> response = BaseResponse.<UserInfoResponse>builder()
                .status(200)
                .isSuccess(true)
                .errorMessage(null)
                .timestamp(LocalDateTime.now())
                .payload(UserInfoResponse.builder()
                        .userId(userDetails.getUserId())
                        .username(userDetails.getUsername())
                        .firstName(userDetails.getFirstName())
                        .lastName(userDetails.getLastName())
                        .build())
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/unique")
    public ResponseEntity<BaseResponse<List<UserInfoResponse>>> findUserByUsernameOrName(@RequestParam String searchKey) throws BaseException {
        log.info("[USER] - search user by username or name");
        BaseResponse<List<UserInfoResponse>> responseSvc = userService.findUserByNameOrUsername(searchKey);
        return ResponseEntity.ok(responseSvc);
    }

}
