package com.nhnacademy.shoppingmall.thread.request.impl;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.domain.PointHistory.PointType;
import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
import com.nhnacademy.shoppingmall.point.service.PointHistoryService;
import com.nhnacademy.shoppingmall.point.service.impl.PointHistoryServiceImpl;
import com.nhnacademy.shoppingmall.thread.request.ChannelRequest;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import java.time.LocalDateTime;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PointChannelRequest extends ChannelRequest {
    private final String userId;
    private final int amount;
    private final PointType pointType;
    private final Integer orderId;
    private final String comment;

    public PointChannelRequest(String userId, int amount, PointType pointType, Integer orderId, String comment) {
        this.userId = userId;
        this.amount = amount;
        this.pointType = pointType;
        this.orderId = orderId;
        this.comment = comment;
    }

    @Override
    public void execute() {
        DbConnectionThreadLocal.initialize();
        //todo#14-5 포인트 적립구현, connection은 point적립이 완료되면 반납합니다.

        try{
            UserService userService = new UserServiceImpl(new UserRepositoryImpl());
            PointHistoryService pointHistoryService = new PointHistoryServiceImpl(new PointHistoryRepositoryImpl());
            if (pointType == PointHistory.PointType.EARN) {
                userService.earnPoint(userId, amount);
            } else {
                userService.usePoint(userId, amount);
            }
            PointHistory pointHistory = new PointHistory(amount, pointType, LocalDateTime.now(),userId,orderId, comment);
            pointHistoryService.savePointHistory(pointHistory);
        } catch (Exception e) {
            log.error("포인트 처리 실패 - userId: {}, amount: {}, type: {}", userId, amount, pointType, e); // 추가
            DbConnectionThreadLocal.setSqlError(true);
        }finally {
            DbConnectionThreadLocal.reset();
        }

    }
}
