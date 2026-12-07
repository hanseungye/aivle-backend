package com.aivle.bookapp.exception;

import lombok.Getter;

/**
 * 우리가 의도적으로 던지는 예외.
 * 어떤 에러인지는 ErrorCode로 표현하고, 응답 변환은 GlobalExceptionHandler가 담당한다.
 */
@Getter
public class BusinessException extends RuntimeException {

    private final ErrorCode errorCode;

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}