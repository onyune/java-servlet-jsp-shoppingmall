package com.nhnacademy.shoppingmall.products.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class ProductNotFoundException extends BusinessException {
    public ProductNotFoundException(int productId){
        super("상품을 찾을 수 없습니다 ID: " + productId);
    }
}
