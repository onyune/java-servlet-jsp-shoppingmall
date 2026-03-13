package com.nhnacademy.shoppingmall.categories.exception;

public class CategoryAlreadyNameException extends RuntimeException {
    public CategoryAlreadyNameException(String categoryName) {
        super("이미 존재하는 카테고리 이름입니다.");
    }
}
