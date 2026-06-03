package com.vynse.chatapp.service;

import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.entity.User;
import com.vynse.chatapp.repository.UserRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        log.info("[LOAD USER] - started");
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User not found for username: " + username));
        return CustomUserDetails.fromUserEntity(user);
    }
}
