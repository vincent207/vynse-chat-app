package com.vynse.chatapp.controller;

import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.dto.request.LoginRequest;
import com.vynse.chatapp.dto.request.RegisterRequest;
import com.vynse.chatapp.dto.response.LoginResponse;
import com.vynse.chatapp.dto.response.RegisterResponse;
import com.vynse.chatapp.dto.response.UserInfoResponse;
import com.vynse.chatapp.exception.BaseException;
import com.vynse.chatapp.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponse>> login(@RequestBody LoginRequest request) throws BaseException {
        BaseResponse<LoginResponse> response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<RegisterResponse>> register(@RequestBody RegisterRequest request) throws Exception {
        BaseResponse<RegisterResponse> response = authService.register(request);
        return ResponseEntity.ok(response);
    }

}
