package com.nhnacademy.shoppingmall.order.repository_order.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class OrderRepositoryImplTest {

    static final String TEST_USER_ID = "orderTestUser";

    OrderRepositoryImpl orderRepository;
    UserRepositoryImpl userRepository;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        orderRepository = new OrderRepositoryImpl();
        userRepository = new UserRepositoryImpl();

        userRepository.save(new User(
                TEST_USER_ID, "주문테스트유저", "password123", "19900101",
                User.Auth.ROLE_USER, 1000, LocalDateTime.now(), null
        ));
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private Order buildOrder() {
        return new Order(0, LocalDateTime.now(), 10000, 0, 1000, "결제 완료", TEST_USER_ID);
    }

    private int saveTestOrder() {
        return orderRepository.save(buildOrder());
    }

    @Test
    @org.junit.jupiter.api.Order(1)
    void save_returnsGeneratedOrderId() {
        int generatedId = orderRepository.save(buildOrder());

        assertThat(generatedId).isGreaterThan(0);
    }

    @Test
    @org.junit.jupiter.api.Order(2)
    void findById_success() {
        int orderId = saveTestOrder();

        Optional<Order> result = orderRepository.findById(orderId);

        assertThat(result).isPresent();
        assertThat(result.get().getOrderId()).isEqualTo(orderId);
        assertThat(result.get().getUserId()).isEqualTo(TEST_USER_ID);
        assertThat(result.get().getTotalAmount()).isEqualTo(10000);
    }

    @Test
    @org.junit.jupiter.api.Order(3)
    void findById_notFound_returnsEmpty() {
        Optional<com.nhnacademy.shoppingmall.order.domain.Order> result = orderRepository.findById(-999);

        assertThat(result).isEmpty();
    }

    @Test
    @org.junit.jupiter.api.Order(4)
    void findAllByUserId_success() {
        saveTestOrder();
        saveTestOrder();

        List<com.nhnacademy.shoppingmall.order.domain.Order> result =
                orderRepository.findAllByUserId(TEST_USER_ID, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result.size()).isGreaterThanOrEqualTo(2);
        assertThat(result).allMatch(o -> o.getUserId().equals(TEST_USER_ID));
    }

    @Test
    @org.junit.jupiter.api.Order(5)
    void findAllByUserId_nonExistentUser_returnsEmptyList() {
        List<com.nhnacademy.shoppingmall.order.domain.Order> result =
                orderRepository.findAllByUserId("nonExistentUser_xyz", 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @org.junit.jupiter.api.Order(6)
    void findAll_success() {
        saveTestOrder();

        List<com.nhnacademy.shoppingmall.order.domain.Order> result =
                orderRepository.findAll(0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
    }

    @Test
    @org.junit.jupiter.api.Order(7)
    void count_increasesAfterSave() {
        int before = orderRepository.count();
        saveTestOrder();

        int after = orderRepository.count();

        assertThat(after).isEqualTo(before + 1);
    }

    @Test
    @org.junit.jupiter.api.Order(8)
    void countByUserId_success() {
        saveTestOrder();
        saveTestOrder();

        int count = orderRepository.countByUserId(TEST_USER_ID);

        assertThat(count).isGreaterThanOrEqualTo(2);
    }

    @Test
    @org.junit.jupiter.api.Order(9)
    void countById_exists_returnsOne() {
        int orderId = saveTestOrder();

        int count = orderRepository.countById(orderId);

        assertThat(count).isEqualTo(1);
    }

    @Test
    @org.junit.jupiter.api.Order(10)
    void countById_notExists_returnsZero() {
        int count = orderRepository.countById(-999);

        assertThat(count).isEqualTo(0);
    }

    @Test
    @org.junit.jupiter.api.Order(11)
    void findAllBySearch_byUserId_success() {
        saveTestOrder();

        List<com.nhnacademy.shoppingmall.order.domain.Order> result =
                orderRepository.findAllBySearch("userId", TEST_USER_ID, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).allMatch(o -> o.getUserId().equals(TEST_USER_ID));
    }

    @Test
    @org.junit.jupiter.api.Order(12)
    void findAllBySearch_byOrderId_success() {
        int orderId = saveTestOrder();

        List<com.nhnacademy.shoppingmall.order.domain.Order> result =
                orderRepository.findAllBySearch("orderId", String.valueOf(orderId), 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result.get(0).getOrderId()).isEqualTo(orderId);
    }

    @Test
    @org.junit.jupiter.api.Order(13)
    void findAllBySearch_byTotalAmount_success() {
        saveTestOrder();

        List<com.nhnacademy.shoppingmall.order.domain.Order> result =
                orderRepository.findAllBySearch("totalAmount", "5000", 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).allMatch(o -> o.getTotalAmount() >= 5000);
    }

    @Test
    @org.junit.jupiter.api.Order(14)
    void countBySearch_byUserId_success() {
        saveTestOrder();

        int count = orderRepository.countBySearch("userId", TEST_USER_ID);

        assertThat(count).isGreaterThanOrEqualTo(1);
    }

    @Test
    @org.junit.jupiter.api.Order(15)
    void countBySearch_byOrderId_invalidKeyword_returnsZero() {
        int count = orderRepository.countBySearch("orderId", "notANumber");

        assertThat(count).isEqualTo(0);
    }
}