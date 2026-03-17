package com.nhnacademy.shoppingmall.common.mvc.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
