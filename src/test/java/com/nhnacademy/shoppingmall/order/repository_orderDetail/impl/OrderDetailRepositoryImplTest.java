package com.nhnacademy.shoppingmall.order.repository_orderDetail.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.repository_order.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OrderDetailRepositoryImplTest {

    static final String TEST_USER_ID = "orderDetailTestUser";

    OrderDetailRepositoryImpl orderDetailRepository;
    OrderRepositoryImpl orderRepository;
    UserRepositoryImpl userRepository;
    ProductRepositoryImpl productRepository;

    int testOrderId;
    int testProductId;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        orderDetailRepository = new OrderDetailRepositoryImpl();
        orderRepository = new OrderRepositoryImpl();
        userRepository = new UserRepositoryImpl();
        productRepository = new ProductRepositoryImpl();

        userRepository.save(new User(
                TEST_USER_ID, "주문상세테스트유저", "password123", "19900101",
                User.Auth.ROLE_USER, 1000, LocalDateTime.now(), null
        ));

        testProductId = productRepository.save(new Product(
                0, "테스트상품", 5000, 100, "test.jpg", new ArrayList<>()
        ));


        testProductId = productRepository.findAll(0, 1)
                .stream()
                .filter(p -> p.getProductName().equals("테스트상품"))
                .findFirst()
                .orElseThrow()
                .getProductId();

        testOrderId = orderRepository.save(new Order(
                0, LocalDateTime.now(), 5000, 0, 500, "결제 완료", TEST_USER_ID
        ));
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private void saveTestOrderDetail() {
        OrderDetail detail = new OrderDetail(0, 2, 5000, 10000, testOrderId, testProductId);
        orderDetailRepository.save(detail);
    }

    @Test
    @org.junit.jupiter.api.Order(1)
    void save_success() {
        OrderDetail detail = new OrderDetail(0, 2, 5000, 10000, testOrderId, testProductId);

        int result = orderDetailRepository.save(detail);

        assertThat(result).isEqualTo(1);
    }

    @Test
    @org.junit.jupiter.api.Order(2)
    void findByOrderId_success() {
        saveTestOrderDetail();

        List<CartItem> result = orderDetailRepository.findByOrderId(testOrderId, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getProductId()).isEqualTo(testProductId);
        assertThat(result.get(0).getQuantity()).isEqualTo(2);
    }

    @Test
    @org.junit.jupiter.api.Order(3)
    void findByOrderId_noDetails_returnsEmptyList() {
        List<CartItem> result = orderDetailRepository.findByOrderId(testOrderId, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @org.junit.jupiter.api.Order(4)
    void findByOrderId_paging_success() {
        saveTestOrderDetail();

        List<CartItem> result = orderDetailRepository.findByOrderId(testOrderId, 0, 1);

        assertThat(result).isNotNull();
        assertThat(result.size()).isLessThanOrEqualTo(1);
    }

    @Test
    @org.junit.jupiter.api.Order(5)
    void countByOrderId_exists_returnsCount() {
        saveTestOrderDetail();

        int count = orderDetailRepository.countByOrderId(testOrderId);

        assertThat(count).isEqualTo(1);
    }

    @Test
    @org.junit.jupiter.api.Order(6)
    void countByOrderId_noDetails_returnsZero() {
        int count = orderDetailRepository.countByOrderId(testOrderId);

        assertThat(count).isEqualTo(0);
    }

    @Test
    @org.junit.jupiter.api.Order(7)
    void countByOrderId_notExistOrderId_returnsZero() {
        int count = orderDetailRepository.countByOrderId(-999);

        assertThat(count).isEqualTo(0);
    }

    @Test
    @org.junit.jupiter.api.Order(8)
    void save_multipleDetails_sameOrder() {
        orderDetailRepository.save(new OrderDetail(0, 1, 5000, 5000, testOrderId, testProductId));
        orderDetailRepository.save(new OrderDetail(0, 3, 5000, 15000, testOrderId, testProductId));

        int count = orderDetailRepository.countByOrderId(testOrderId);

        assertThat(count).isEqualTo(2);
    }
}