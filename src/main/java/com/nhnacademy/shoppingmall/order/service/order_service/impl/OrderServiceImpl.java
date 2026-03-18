package com.nhnacademy.shoppingmall.order.service.order_service.impl;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.exception.OrderIdNotFoundException;
import com.nhnacademy.shoppingmall.order.exception.OutOfStockException;
import com.nhnacademy.shoppingmall.order.repository_order.OrderRepository;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.user.service.UserService;

import java.security.InvalidParameterException;
import java.time.LocalDateTime;
import java.util.InvalidPropertiesFormatException;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final UserService userService;
    private final ProductService productService;
    private final PointHistoryRepository pointHistoryRepository;

    public OrderServiceImpl(OrderRepository orderRepository, OrderDetailRepository orderDetailRepository, UserService userService, ProductService productService, PointHistoryRepository pointHistoryRepository) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.userService = userService;
        this.productService = productService;
        this.pointHistoryRepository = pointHistoryRepository;
    }

    @Override
    public void placeOrder(String userId, List<CartItem> cartItems, int usedPoint) {
        if(userId == null || userId.isBlank()){
            throw new IllegalArgumentException("유효하지 않은 사용자입니다.");
        }

        if(cartItems == null || cartItems.isEmpty()){
            throw new IllegalArgumentException("주문할 상품이 없습니다.");
        }

        if(usedPoint < 0){
            throw new IllegalArgumentException("사용할 포인트는 0 이상이어야 합니다.");
        }

        int totalAmount = 0;

        for(CartItem item : cartItems){
            if(productService.getProduct(item.getProductId()).getProductStock() < item.getQuantity()){
                throw new OutOfStockException("재고가 부족한 상품이 있습니다 ! " + item.getProductName());
            }
            totalAmount += item.getQuantity() * item.getProductPrice();
        }

        int userCurrentPoint = userService.getUser(userId).getUserPoint();
        if(userCurrentPoint < usedPoint){
            throw new RuntimeException("잔여 포인트가 부족합니다.");
        }

        int rewardAmount = (int) (totalAmount * 0.1);

        Order order = new Order(0, LocalDateTime.now(), totalAmount, usedPoint, rewardAmount, "결제 완료", userId);
        int generatedOrderid = orderRepository.save(order);

        for(CartItem item : cartItems){
            OrderDetail detail = new OrderDetail(0, item.getQuantity(), item.getProductPrice()
                    , item.getQuantity() * item.getProductPrice(), generatedOrderid, item.getProductId());
            orderDetailRepository.save(detail);

            productService.updateStock(item.getProductId(), -item.getQuantity());
        }

        if(usedPoint > 0){
            userService.usePoint(userId, usedPoint);
            PointHistory usedHistory = new PointHistory(
                    usedPoint,
                    PointHistory.PointType.USE,
                    LocalDateTime.now(),
                    userId,
                    generatedOrderid,
                    "상품 결제 포인트 사용"
            );
            pointHistoryRepository.save(usedHistory);
        }

        new Thread(() -> {
            try {
                userService.earnPoint(userId, rewardAmount);
                PointHistory earnHistory = new PointHistory(
                        rewardAmount,
                        PointHistory.PointType.EARN,
                        LocalDateTime.now(),
                        userId,
                        generatedOrderid,
                        "상품 구매 리워드 적립"
                );
                pointHistoryRepository.save(earnHistory);
                log.info("포인트 적립 성공 Point: +{}, User: {}", rewardAmount, userId);
            } catch (Exception e) {
                log.error("포인트 적립 실패 User ID: {}, Error = {}", userId, e.getMessage());
            }
        }).start();
    }

    @Override
    public Page<Order> getOrderList(String userId, int page, int pageSize) {
        if (page < 1) {
            throw new InvalidParameterException("페이지 번호는 1보다 커야 합니다.");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new InvalidParameterException("페이지 크기는 1에서 100 사이여야 합니다.");
        }
        int offset = (page - 1) * pageSize;
        int limit = pageSize;
        List<Order> orders = orderRepository.findAllByUserId(userId, offset, limit);

        return new Page<>(orders, getTotalCountByUserId(userId));
    }

    @Override
    public Page<Order> getAllOrder(int page, int pageSize) {
        if (page < 1) {
            throw new InvalidParameterException("페이지 번호는 1보다 커야 합니다.");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new InvalidParameterException("페이지 크기는 1에서 100 사이여야 합니다.");
        }

        int offset = (page - 1) * pageSize;
        int limit = pageSize;

        List<Order> orders = orderRepository.findAll(offset, limit);
        long totalCount = orderRepository.count();
        return new Page<>(orders, totalCount);
    }

    @Override
    public Page<Order> getAllOrderBySearch(String searchType, String keyword, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        int limit = pageSize;

        List<Order> orders = orderRepository.findAllBySearch(searchType, keyword, offset, limit);
        long totalCount = orderRepository.countBySearch(searchType, keyword);

        return new Page<>(orders, totalCount);
    }

    @Override
    public Order getOrder(int orderId) {
        if(orderId <= 0){
            throw new InvalidParameterException("유효하지 않은 주문 번호입니다. (ID: " + orderId + ")");
        }

        return orderRepository.findById(orderId)
                .orElseThrow(()-> new OrderIdNotFoundException(orderId));
    }

    @Override
    public int getTotalCountByUserId(String userId) {
        return orderRepository.countByUserId(userId);
    }

    @Override
    public int getTotalCount() {
        return orderRepository.count();
    }

}
