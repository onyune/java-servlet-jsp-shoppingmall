package com.nhnacademy.shoppingmall.order.service.order_detail_service;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;

public interface OrderDetailService {
    Page<CartItem> getOrderDetail(int orderId, int page, int pageSize);
}
