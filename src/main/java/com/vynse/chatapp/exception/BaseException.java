package com.vynse.chatapp.exception;

import com.vynse.chatapp.constant.ErrorMessageConstant;
import lombok.Getter;

@Getter
public class BaseException extends Exception {

    private final int httpStatus;
    private final String errorCode;

    public BaseException(String message, int httpStatus, String errorCode) {
        super(message);
        this.httpStatus = httpStatus;
        this.errorCode = errorCode;
    }

    public BaseException(ErrorMessageConstant error) {
        super(error.getErrorMessage());
        this.httpStatus = error.getHttpStatus();
        this.errorCode = error.getErrorCode();
    }

}
