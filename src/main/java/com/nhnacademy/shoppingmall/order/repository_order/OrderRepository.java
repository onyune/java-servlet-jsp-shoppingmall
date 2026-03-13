package com.nhnacademy.shoppingmall.order.repository_order;


import com.nhnacademy.shoppingmall.order.domain.Order;

import java.util.List;

public interface OrderRepository {
    int save(Order order);
    List<Order> findAllByUserId(String userId, int offset, int limit);
    int countByUserId(String userId);
    List<Order> findAllOrders(int offset, int limit);
    int countAllOrders();

}
