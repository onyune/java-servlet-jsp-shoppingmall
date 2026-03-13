package com.nhnacademy.shoppingmall.order.service.order_service;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.order.domain.Order;

import java.util.List;

public interface OrderService {
    void placeOrder(String userId, List<CartItem> cartItems, int usedPoint);
    List<Order> getOrderList(String userId, int page, int pageSize);
    List<Order> getAllOrderList(int page, int pageSize); // 관리자
    int getAllOrderCount(); // 관리자
    int getTotalCount(String userId);
}
