package com.nhnacademy.shoppingmall.user.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class UserNotFoundException extends BusinessException {
    public UserNotFoundException(String userId){
        super(String.format("user not found:"+userId));
    }
}
