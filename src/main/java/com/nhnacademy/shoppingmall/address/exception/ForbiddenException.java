package com.nhnacademy.shoppingmall.address.exception;

// 신규 추가
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}