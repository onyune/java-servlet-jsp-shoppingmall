package com.nhnacademy.shoppingmall.order.repository_order;


import com.nhnacademy.shoppingmall.order.domain.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    int save(Order order);
    List<Order> findAllByUserId(String userId, int offset, int limit);
    int countByUserId(String userId);
    Optional<Order> findById(int orderId);
    List<Order> findAll(int offset, int limit);
    int count();
    int countById(int orderId);

    List<Order> findAllBySearch(String searchType, String keyword, int offset, int limit);
    int countBySearch(String searchType, String keyword);
}
