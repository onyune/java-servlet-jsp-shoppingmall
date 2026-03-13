package com.nhnacademy.shoppingmall.order.service.order_detail_service.impl;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.exception.OrderIdNotFoundException;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
import java.util.List;

public class OrderDetailServiceImpl implements OrderDetailService {
    private final OrderDetailRepository orderDetailRepository;

    public OrderDetailServiceImpl(OrderDetailRepository orderDetailRepository) {
        this.orderDetailRepository = orderDetailRepository;
    }

    @Override
    public Page<CartItem> getOrderDetail(int orderId, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        if(orderDetailRepository.countByOrderId(orderId)==0){
            throw new OrderIdNotFoundException(orderId);
        }

        List<CartItem> cartItemList = orderDetailRepository.findByOrderId(orderId,offset,pageSize);
        long totalCount = orderDetailRepository.countByOrderId(orderId);
        return new Page<>(cartItemList, totalCount);
    }


}
