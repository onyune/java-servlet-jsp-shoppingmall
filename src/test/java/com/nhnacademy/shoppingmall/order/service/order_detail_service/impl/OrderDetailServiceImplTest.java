package com.nhnacademy.shoppingmall.order.service.order_detail_service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.exception.OrderIdNotFoundException;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderDetailServiceImplTest {

    @Mock
    OrderDetailRepository orderDetailRepository;

    @InjectMocks
    OrderDetailServiceImpl orderDetailService;

    static final int TEST_ORDER_ID = 1;
    static final int TEST_PRODUCT_ID = 10;

    private CartItem buildCartItem() {
        return new CartItem(TEST_PRODUCT_ID, "테스트상품", 5000, "test.jpg", 2);
    }

    @Test
    void getOrderDetail_success() {
        List<CartItem> mockItems = List.of(buildCartItem());
        when(orderDetailRepository.countByOrderId(TEST_ORDER_ID)).thenReturn(1);
        when(orderDetailRepository.findByOrderId(TEST_ORDER_ID, 0, 10)).thenReturn(mockItems);

        Page<CartItem> result = orderDetailService.getOrderDetail(TEST_ORDER_ID, 1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(orderDetailRepository, times(2)).countByOrderId(TEST_ORDER_ID);
        verify(orderDetailRepository, times(1)).findByOrderId(TEST_ORDER_ID, 0, 10);
    }

    @Test
    void getOrderDetail_notFound_throwsOrderIdNotFoundException() {
        when(orderDetailRepository.countByOrderId(TEST_ORDER_ID)).thenReturn(0);

        assertThatThrownBy(() -> orderDetailService.getOrderDetail(TEST_ORDER_ID, 1, 10))
                .isInstanceOf(OrderIdNotFoundException.class);

        verify(orderDetailRepository, never()).findByOrderId(anyInt(), anyInt(), anyInt());
    }

    @Test
    void getOrderDetail_secondPage_success() {
        List<CartItem> mockItems = List.of(buildCartItem());
        when(orderDetailRepository.countByOrderId(TEST_ORDER_ID)).thenReturn(11);
        when(orderDetailRepository.findByOrderId(TEST_ORDER_ID, 10, 10)).thenReturn(mockItems);

        Page<CartItem> result = orderDetailService.getOrderDetail(TEST_ORDER_ID, 2, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(11);
        verify(orderDetailRepository, times(1)).findByOrderId(TEST_ORDER_ID, 10, 10);
    }

    @Test
    void getOrderDetail_multipleItems_success() {
        List<CartItem> mockItems = List.of(
                buildCartItem(),
                new CartItem(20, "다른상품", 3000, "other.jpg", 1)
        );
        when(orderDetailRepository.countByOrderId(TEST_ORDER_ID)).thenReturn(2);
        when(orderDetailRepository.findByOrderId(TEST_ORDER_ID, 0, 10)).thenReturn(mockItems);

        Page<CartItem> result = orderDetailService.getOrderDetail(TEST_ORDER_ID, 1, 10);

        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getTotalCount()).isEqualTo(2);
    }
}