package com.vynse.chatapp.exception;

import com.vynse.chatapp.constant.ErrorMessageConstant;
import com.vynse.chatapp.dto.BaseResponse;
import jakarta.servlet.ServletException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class CustomExceptionHandler {

    @ExceptionHandler(BaseException.class)
    public ResponseEntity<BaseResponse<Void>> handleBaseException(BaseException exception) {
        final String serviceName = "[BASE EXCEPTION]";
        log.error("{} - caught an error, errorCode: {}, errorMessage: {}", serviceName, exception.getErrorCode(), exception.getMessage());
        return ResponseEntity.status(exception.getHttpStatus())
                .body(BaseResponse.error(exception.getHttpStatus(),
                        exception.getErrorCode(),
                        exception.getMessage()));

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BaseResponse<Void>> handleException(Exception exception) {
        final String serviceName = "[EXCEPTION]";
        ErrorMessageConstant error = ErrorMessageConstant.GENERAL_ERROR;
        log.error("{} - caught an error, errorCode: {}, errorMessage: {}", serviceName, error.getErrorCode(), exception.getMessage());
        return ResponseEntity.status(error.getHttpStatus())
                .body(BaseResponse.error(error.getHttpStatus(),
                        error.getErrorCode(),
                        error.getErrorMessage()));

    }

}
