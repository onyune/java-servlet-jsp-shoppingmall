package com.nhnacademy.shoppingmall.order.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class OrderIdNotFoundException extends BusinessException {
    public OrderIdNotFoundException(int orderId) {
        super("해당 orderId를 찾을 수 없습니다. orderId="+orderId);
    }
}
