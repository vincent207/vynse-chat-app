package com.vynse.chatapp.service;

import com.vynse.chatapp.constant.ErrorMessageConstant;
import com.vynse.chatapp.constant.GeneralConstant;
import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.dto.request.LoginRequest;
import com.vynse.chatapp.dto.request.RegisterRequest;
import com.vynse.chatapp.dto.response.LoginResponse;
import com.vynse.chatapp.dto.response.RegisterResponse;
import com.vynse.chatapp.entity.User;
import com.vynse.chatapp.exception.BaseException;
import com.vynse.chatapp.repository.UserRepository;
import com.vynse.chatapp.util.CacheUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final CacheUtil cacheUtil;

    public BaseResponse<RegisterResponse> register(RegisterRequest request) throws Exception {
        final String serviceName = "[REGISTER]";
        log.info("{} - started", serviceName);

        User user = userRepository.save(User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .password(passwordEncoder.encode(request.getPassword()))
                .username(request.getUsername())
                .build());

        return BaseResponse.<RegisterResponse>builder()
                .isSuccess(true)
                .payload(RegisterResponse.builder()
                        .userId(user.getId())
                        .build())
                .errorMessage(null)
                .status(HttpServletResponse.SC_OK)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public BaseResponse<LoginResponse> login(LoginRequest request) throws BaseException {
        final String serviceName = "[LOGIN]";
        log.info("{} - started", serviceName);

        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(() -> new BaseException(ErrorMessageConstant.USERNAME_NOT_FOUND));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BaseException(ErrorMessageConstant.INVALID_CREDENTIALS);
        }

        String jwt = jwtService.generateToken(user);
        //Put user to cache to prevent overload in database when user hit request
        CustomUserDetails customUserDetails = CustomUserDetails.fromUserEntity(user);
        cacheUtil.put(GeneralConstant.USER_CACHE_PREFIX + user.getUsername(), customUserDetails);

        return BaseResponse.<LoginResponse>builder()
                .isSuccess(true)
                .status(HttpServletResponse.SC_OK)
                .errorMessage(null)
                .payload(LoginResponse.builder()
                        .userId(user.getId())
                        .accessToken(jwt)
                        .build())
                .timestamp(LocalDateTime.now())
                .build();
    }

}
