package com.nhnacademy.shoppingmall.point.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.point.service.PointHistoryService;
import java.util.List;
import java.util.Objects;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PointHistoryServiceImpl implements PointHistoryService {
    private final PointHistoryRepository pointHistoryRepository;

    public PointHistoryServiceImpl(PointHistoryRepository pointHistoryRepository) {
        this.pointHistoryRepository = pointHistoryRepository;
    }

    @Override
    public void savePointHistory(PointHistory pointHistory) {
        if(Objects.isNull(pointHistory)){
            throw new IllegalArgumentException("pointHistory 객체가 null 입니다.");
        }
        if(pointHistory.getUserId() == null){
            throw new IllegalArgumentException("userId가 null 입니다.");
        }

        pointHistoryRepository.save(pointHistory);
    }

    @Override
    public Page<PointHistory> getPointHistoriesByUserId(String userId, int page, int pageSize) {
        if(userId==null){
            throw new IllegalArgumentException("userId가 null 입니다.");
        }
        int offset = (page - 1) * pageSize;
        List<PointHistory> pointHistories = pointHistoryRepository.findByUserId(userId, offset, pageSize);
        int totalCount = pointHistoryRepository.countByUserId(userId);
        return new Page<>(pointHistories, totalCount);
    }
}
