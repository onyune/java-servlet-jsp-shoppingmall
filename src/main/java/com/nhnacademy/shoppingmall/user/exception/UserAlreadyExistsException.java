package com.nhnacademy.shoppingmall.user.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class UserAlreadyExistsException extends BusinessException {
    public UserAlreadyExistsException(String userId){
        super(String.format("이미 존재하는 아이디입니다 id: %s", userId));
    }
}
