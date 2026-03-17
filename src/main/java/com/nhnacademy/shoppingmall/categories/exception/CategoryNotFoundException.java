package com.nhnacademy.shoppingmall.categories.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class CategoryNotFoundException extends BusinessException {
    public CategoryNotFoundException(int categoryId) {
        super("카테고리를 찾을 수 없습니다 id: {}"+ categoryId);
    }
}
