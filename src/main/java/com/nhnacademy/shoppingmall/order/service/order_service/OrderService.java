package com.nhnacademy.shoppingmall.order.service.order_service;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import java.util.List;

public interface OrderService {
    void placeOrder(String userId, List<CartItem> cartItems, int usedPoint);
    Page<Order> getOrderList(String userId, int page, int pageSize);
    Order getOrder(int orderId);
    Page<Order> getAllOrder(int page, int pageSize);
    int getTotalCountByUserId(String userId);
    int getTotalCount();
    Page<Order> getAllOrderBySearch(String searchType, String keyword, int page, int pageSize);
}
