package com.nhnacademy.shoppingmall.point.repository;

import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import java.util.List;

public interface PointHistoryRepository {
    int save(PointHistory pointHistory);
    List<PointHistory> findByUserId(String userId, int offset, int pageSize);
    int countByUserId(String userId);
}