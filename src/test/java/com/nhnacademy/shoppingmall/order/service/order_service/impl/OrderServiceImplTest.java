package com.nhnacademy.shoppingmall.order.service.order_service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.exception.OrderIdNotFoundException;
import com.nhnacademy.shoppingmall.order.exception.OutOfStockException;
import com.nhnacademy.shoppingmall.order.repository_order.OrderRepository;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.service.UserService;
import java.security.InvalidParameterException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    OrderRepository orderRepository;

    @Mock
    OrderDetailRepository orderDetailRepository;

    @Mock
    UserService userService;

    @Mock
    ProductService productService;

    @Mock
    PointHistoryRepository pointHistoryRepository;

    @InjectMocks
    OrderServiceImpl orderService;

    static final String TEST_USER_ID = "testUser01";
    static final int TEST_ORDER_ID = 1;
    static final int TEST_PRODUCT_ID = 10;
    static final int TEST_PRODUCT_PRICE = 5000;
    static final int TEST_PRODUCT_STOCK = 100;

    private User buildUser(int point) {
        return new User(TEST_USER_ID, "테스트유저", "pass", "19900101",
                User.Auth.ROLE_USER, point, LocalDateTime.now(), null);
    }

    private Product buildProduct() {
        return new Product(TEST_PRODUCT_ID, "테스트상품", TEST_PRODUCT_PRICE,
                TEST_PRODUCT_STOCK, "test.jpg", new ArrayList<>());
    }

    private CartItem buildCartItem(int quantity) {
        return new CartItem(TEST_PRODUCT_ID, "테스트상품", TEST_PRODUCT_PRICE, "test.jpg", quantity);
    }

    private Order buildOrder() {
        return new Order(TEST_ORDER_ID, LocalDateTime.now(), 10000, 0, 1000, "결제 완료", TEST_USER_ID);
    }


    @Test
    void placeOrder_success_withoutPoint() {
        List<CartItem> cartItems = List.of(buildCartItem(2));

        when(productService.getProduct(TEST_PRODUCT_ID)).thenReturn(buildProduct());
        when(userService.getUser(TEST_USER_ID)).thenReturn(buildUser(0));
        when(orderRepository.save(any(Order.class))).thenReturn(TEST_ORDER_ID);

        assertThatCode(() -> orderService.placeOrder(TEST_USER_ID, cartItems, 0))
                .doesNotThrowAnyException();

        verify(orderRepository, times(1)).save(any(Order.class));
        verify(orderDetailRepository, times(1)).save(any(OrderDetail.class));
        verify(productService, times(1)).updateStock(TEST_PRODUCT_ID, -2);
    }

    @Test
    void placeOrder_success_withPoint() {
        List<CartItem> cartItems = List.of(buildCartItem(1));
        int usedPoint = 500;

        when(productService.getProduct(TEST_PRODUCT_ID)).thenReturn(buildProduct());
        when(userService.getUser(TEST_USER_ID)).thenReturn(buildUser(1000));
        when(orderRepository.save(any(Order.class))).thenReturn(TEST_ORDER_ID);

        assertThatCode(() -> orderService.placeOrder(TEST_USER_ID, cartItems, usedPoint))
                .doesNotThrowAnyException();

        verify(userService, times(1)).usePoint(TEST_USER_ID, usedPoint);
        verify(pointHistoryRepository, atLeastOnce()).save(any(PointHistory.class));
    }

    @Test
    void placeOrder_nullUserId_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> orderService.placeOrder(null, List.of(buildCartItem(1)), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효하지 않은 사용자입니다.");

        verify(orderRepository, never()).save(any());
    }

    @Test
    void placeOrder_blankUserId_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> orderService.placeOrder("  ", List.of(buildCartItem(1)), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효하지 않은 사용자입니다.");

        verify(orderRepository, never()).save(any());
    }

    @Test
    void placeOrder_nullCartItems_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> orderService.placeOrder(TEST_USER_ID, null, 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("주문할 상품이 없습니다.");

        verify(orderRepository, never()).save(any());
    }

    @Test
    void placeOrder_emptyCartItems_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> orderService.placeOrder(TEST_USER_ID, new ArrayList<>(), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("주문할 상품이 없습니다.");

        verify(orderRepository, never()).save(any());
    }

    @Test
    void placeOrder_negativeUsedPoint_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> orderService.placeOrder(TEST_USER_ID, List.of(buildCartItem(1)), -1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("사용할 포인트는 0 이상이어야 합니다.");

        verify(orderRepository, never()).save(any());
    }

    @Test
    void placeOrder_outOfStock_throwsOutOfStockException() {
        CartItem cartItem = buildCartItem(200); // 재고(100) 초과
        Product lowStockProduct = new Product(TEST_PRODUCT_ID, "테스트상품", TEST_PRODUCT_PRICE,
                50, "test.jpg", new ArrayList<>());

        when(productService.getProduct(TEST_PRODUCT_ID)).thenReturn(lowStockProduct);

        assertThatThrownBy(() -> orderService.placeOrder(TEST_USER_ID, List.of(cartItem), 0))
                .isInstanceOf(OutOfStockException.class);

        verify(orderRepository, never()).save(any());
    }

    @Test
    void placeOrder_insufficientPoint_throwsRuntimeException() {
        List<CartItem> cartItems = List.of(buildCartItem(1));

        when(productService.getProduct(TEST_PRODUCT_ID)).thenReturn(buildProduct());
        when(userService.getUser(TEST_USER_ID)).thenReturn(buildUser(100)); // 포인트 100

        assertThatThrownBy(() -> orderService.placeOrder(TEST_USER_ID, cartItems, 500)) // 500 사용 시도
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("잔여 포인트가 부족합니다.");

        verify(orderRepository, never()).save(any());
    }


    @Test
    void getOrderList_success() {
        List<Order> mockOrders = List.of(buildOrder());
        when(orderRepository.findAllByUserId(TEST_USER_ID, 0, 10)).thenReturn(mockOrders);
        when(orderRepository.countByUserId(TEST_USER_ID)).thenReturn(1);

        Page<Order> result = orderService.getOrderList(TEST_USER_ID, 1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(orderRepository, times(1)).findAllByUserId(TEST_USER_ID, 0, 10);
    }

    @Test
    void getOrderList_invalidPage_throwsInvalidParameterException() {
        assertThatThrownBy(() -> orderService.getOrderList(TEST_USER_ID, 0, 10))
                .isInstanceOf(InvalidParameterException.class);
    }

    @Test
    void getOrderList_invalidPageSize_throwsInvalidParameterException() {
        assertThatThrownBy(() -> orderService.getOrderList(TEST_USER_ID, 1, 0))
                .isInstanceOf(InvalidParameterException.class);
    }


    @Test
    void getAllOrder_success() {
        List<Order> mockOrders = List.of(buildOrder());
        when(orderRepository.findAll(0, 10)).thenReturn(mockOrders);
        when(orderRepository.count()).thenReturn(1);

        Page<Order> result = orderService.getAllOrder(1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
    }

    @Test
    void getAllOrder_invalidPage_throwsInvalidParameterException() {
        assertThatThrownBy(() -> orderService.getAllOrder(0, 10))
                .isInstanceOf(InvalidParameterException.class);
    }


    @Test
    void getAllOrderBySearch_success() {
        List<Order> mockOrders = List.of(buildOrder());
        when(orderRepository.findAllBySearch("userId", TEST_USER_ID, 0, 10)).thenReturn(mockOrders);
        when(orderRepository.countBySearch("userId", TEST_USER_ID)).thenReturn(1);

        Page<Order> result = orderService.getAllOrderBySearch("userId", TEST_USER_ID, 1, 10);

        assertThat(result.getContent()).hasSize(1);
        verify(orderRepository, times(1)).findAllBySearch("userId", TEST_USER_ID, 0, 10);
    }


    @Test
    void getOrder_success() {
        when(orderRepository.findById(TEST_ORDER_ID)).thenReturn(Optional.of(buildOrder()));

        Order result = orderService.getOrder(TEST_ORDER_ID);

        assertThat(result).isNotNull();
        assertThat(result.getOrderId()).isEqualTo(TEST_ORDER_ID);
        verify(orderRepository, times(1)).findById(TEST_ORDER_ID);
    }

    @Test
    void getOrder_invalidOrderId_throwsInvalidParameterException() {
        assertThatThrownBy(() -> orderService.getOrder(0))
                .isInstanceOf(InvalidParameterException.class);

        verify(orderRepository, never()).findById(anyInt());
    }

    @Test
    void getOrder_notFound_throwsOrderIdNotFoundException() {
        when(orderRepository.findById(TEST_ORDER_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> orderService.getOrder(TEST_ORDER_ID))
                .isInstanceOf(OrderIdNotFoundException.class);
    }


    @Test
    void getTotalCount_success() {
        when(orderRepository.count()).thenReturn(5);

        int result = orderService.getTotalCount();

        assertThat(result).isEqualTo(5);
        verify(orderRepository, times(1)).count();
    }

    @Test
    void getTotalCountByUserId_success() {
        when(orderRepository.countByUserId(TEST_USER_ID)).thenReturn(3);

        int result = orderService.getTotalCountByUserId(TEST_USER_ID);

        assertThat(result).isEqualTo(3);
        verify(orderRepository, times(1)).countByUserId(TEST_USER_ID);
    }
}