package com.vynse.chatapp.constant;

import jakarta.servlet.http.HttpServletResponse;
import lombok.Getter;

@Getter
public enum ErrorMessageConstant {

    ACCESS_TOKEN_REQUIRED("ERR400001", "Access token is required.", HttpServletResponse.SC_BAD_REQUEST),
    USERNAME_NOT_FOUND("ERR404001", "Username not found.", HttpServletResponse.SC_NOT_FOUND),
    INVALID_CREDENTIALS("ERR403001", "Invalid credentials.", HttpServletResponse.SC_FORBIDDEN),
    ACCESS_DENIED("ERR403999", "Access denied.", HttpServletResponse.SC_FORBIDDEN),
    UNAUTHORIZED("ERR401999", "Unauthorized user.", HttpServletResponse.SC_UNAUTHORIZED),
    GENERAL_ERROR("ERR500999", "General error.", HttpServletResponse.SC_INTERNAL_SERVER_ERROR);

    private final String errorCode;
    private final String errorMessage;
    private final int httpStatus;

    ErrorMessageConstant(String errorCode, String errorMessage, int httpStatus) {
        this.errorCode = errorCode;
        this.httpStatus = httpStatus;
        this.errorMessage = errorMessage;
    }

}
