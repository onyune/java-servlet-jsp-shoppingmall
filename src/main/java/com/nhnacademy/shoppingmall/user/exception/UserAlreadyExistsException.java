package com.nhnacademy.shoppingmall.user.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String userId){
        super(String.format("이미 존재하는 아이디입니다 id: %s", userId));
    }
}
