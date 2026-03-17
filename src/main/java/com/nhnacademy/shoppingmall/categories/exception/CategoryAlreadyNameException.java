package com.nhnacademy.shoppingmall.categories.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class CategoryAlreadyNameException extends BusinessException {
    public CategoryAlreadyNameException(String categoryName) {
        super("이미 존재하는 카테고리 이름입니다. name="+categoryName);
    }
}
