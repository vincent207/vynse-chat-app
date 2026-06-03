package com.vynse.chatapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BaseResponse<T> {
    private boolean isSuccess;
    private int status;
    private T payload;
    private ErrorMessage errorMessage;
    private LocalDateTime timestamp;

    public static BaseResponse<Void> error(int status, String errorCode, String message) {
        return BaseResponse.<Void>builder()
                .isSuccess(false)
                .status(status)
                .errorMessage(ErrorMessage.builder()
                        .errorMessage(message)
                        .errorCode(errorCode)
                        .build())
                .payload(null)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
