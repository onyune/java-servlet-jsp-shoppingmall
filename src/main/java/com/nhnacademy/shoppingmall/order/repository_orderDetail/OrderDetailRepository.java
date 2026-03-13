package com.nhnacademy.shoppingmall.order.repository_orderDetail;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import java.util.List;

public interface OrderDetailRepository {
    int save(OrderDetail orderDetail);
    List<CartItem> findByOrderId(int orderId, int offset, int pageSize);
    int countByOrderId(int orderId);
}
