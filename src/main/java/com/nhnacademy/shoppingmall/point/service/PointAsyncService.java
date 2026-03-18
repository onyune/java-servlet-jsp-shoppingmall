package com.nhnacademy.shoppingmall.point.service;

import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.user.service.UserService;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PointAsyncService {

    private final UserService userService;
    private final PointHistoryRepository pointHistoryRepository;

    @Async("pointTaskExecutor")
    @Transactional
    public void earnPointAsync(String userId, int amount, Integer orderId, String comment) {
        try {
            userService.earnPoint(userId, amount);
            PointHistory earnHistory = new PointHistory(
                    amount,
                    PointHistory.PointType.EARN,
                    LocalDateTime.now(),
                    userId,
                    orderId,
                    comment
            );
            pointHistoryRepository.save(earnHistory);
            log.info("포인트 적립 성공 Point: +{}, User: {}", amount, userId);
        } catch (Exception e) {
            log.error("포인트 적립 실패 User ID: {}, Error = {}", userId, e.getMessage());
        }
    }
}