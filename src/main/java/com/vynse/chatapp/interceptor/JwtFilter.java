package com.vynse.chatapp.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vynse.chatapp.constant.ErrorMessageConstant;
import com.vynse.chatapp.constant.GeneralConstant;
import com.vynse.chatapp.dto.BaseResponse;
import com.vynse.chatapp.dto.CustomUserDetails;
import com.vynse.chatapp.service.CustomUserDetailsService;
import com.vynse.chatapp.service.JwtService;
import com.vynse.chatapp.util.CacheUtil;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService customUserDetailsService;
    private final CacheUtil cacheUtil;
    private final ObjectMapper objectMapper;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = extractToken(request);
        boolean isTokenValid;
        try {
            isTokenValid = jwtService.isValidToken(token);
        } catch (Exception e) {
            log.error("[JWT INVALID] - invalid token expired / wrong credentials");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/json");
            ErrorMessageConstant error = ErrorMessageConstant.UNAUTHORIZED;
            BaseResponse<Void> body = BaseResponse.error(HttpServletResponse.SC_UNAUTHORIZED, error.getErrorCode(), error.getErrorMessage());
            response.getWriter().write(objectMapper.writeValueAsString(body));

            return;
        }
        if (token != null && isTokenValid) {
            String username = jwtService.extractUsername(token);

            if(username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                //Check if user exists in cache values
                UserDetails userDetails = (CustomUserDetails) cacheUtil.get(GeneralConstant.USER_CACHE_PREFIX + username);
                if(userDetails == null) {
                    userDetails = customUserDetailsService.loadUserByUsername(username);
                    cacheUtil.put(GeneralConstant.USER_CACHE_PREFIX + username, userDetails);
                }
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        }

        filterChain.doFilter(request, response);
    }

    public String extractToken(HttpServletRequest request) {
        String header = request.getHeader(GeneralConstant.AUTHORIZATION_HEADER_VALUE);
        if (StringUtils.hasText(header) && header.startsWith(GeneralConstant.BEARER_HEADER_AUTH_VALUE)) {
            return header.substring(7);
        }

        return null;
    }

    @Override
    public boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        return path.startsWith("/api/auth") || path.startsWith("/ws");
    }
}
