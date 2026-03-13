package com.nhnacademy.shoppingmall.order.exception;

public class OrderIdNotFoundException extends RuntimeException {
    public OrderIdNotFoundException(int orderId) {
        super("해당 orderId를 찾을 수 없습니다. orderId="+orderId);
    }
}
