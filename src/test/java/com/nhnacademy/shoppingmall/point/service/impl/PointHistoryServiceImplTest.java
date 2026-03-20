package com.nhnacademy.shoppingmall.point.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.domain.PointHistory.PointType;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PointHistoryServiceImplTest {

    @Mock
    PointHistoryRepository pointHistoryRepository;

    @InjectMocks
    PointHistoryServiceImpl pointHistoryService;

    static final String TEST_USER_ID = "testUser01";

    private PointHistory buildEarnHistory() {
        return new PointHistory(
                500,
                PointType.EARN,
                LocalDateTime.now(),
                TEST_USER_ID,
                null,
                "구매 적립"
        );
    }

    private PointHistory buildUseHistory() {
        return new PointHistory(
                200,
                PointType.USE,
                LocalDateTime.now(),
                TEST_USER_ID,
                1,
                "포인트 사용"
        );
    }


    @Test
    @Order(1)
    void savePointHistory_earn_success() {
        PointHistory history = buildEarnHistory();
        when(pointHistoryRepository.save(history)).thenReturn(1);

        assertThatCode(() -> pointHistoryService.savePointHistory(history))
                .doesNotThrowAnyException();

        verify(pointHistoryRepository, times(1)).save(history);
    }

    @Test
    @Order(2)
    void savePointHistory_use_success() {
        PointHistory history = buildUseHistory();
        when(pointHistoryRepository.save(history)).thenReturn(1);

        assertThatCode(() -> pointHistoryService.savePointHistory(history))
                .doesNotThrowAnyException();

        verify(pointHistoryRepository, times(1)).save(history);
    }

    @Test
    @Order(3)
    void savePointHistory_nullHistory_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> pointHistoryService.savePointHistory(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("pointHistory 객체가 null 입니다.");

        verify(pointHistoryRepository, never()).save(any());
    }

    @Test
    @Order(4)
    void savePointHistory_nullUserId_throwsIllegalArgumentException() {
        PointHistory history = new PointHistory(
                500,
                PointType.EARN,
                LocalDateTime.now(),
                null,
                null,
                "적립"
        );

        assertThatThrownBy(() -> pointHistoryService.savePointHistory(history))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("userId가 null 입니다.");

        verify(pointHistoryRepository, never()).save(any());
    }


    @Test
    @Order(5)
    void getPointHistoriesByUserId_success() {
        List<PointHistory> mockList = List.of(buildEarnHistory(), buildUseHistory());
        when(pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 10)).thenReturn(mockList);
        when(pointHistoryRepository.countByUserId(TEST_USER_ID)).thenReturn(2);

        Page<PointHistory> result = pointHistoryService.getPointHistoriesByUserId(TEST_USER_ID, 1, 10);

        assertThat(result.getContent()).hasSize(2);
        assertThat(result.getTotalCount()).isEqualTo(2);
        verify(pointHistoryRepository, times(1)).findByUserId(TEST_USER_ID, 0, 10);
        verify(pointHistoryRepository, times(1)).countByUserId(TEST_USER_ID);
    }

    @Test
    @Order(6)
    void getPointHistoriesByUserId_secondPage_offsetCalculation() {
        List<PointHistory> mockList = List.of(buildEarnHistory());
        when(pointHistoryRepository.findByUserId(TEST_USER_ID, 5, 5)).thenReturn(mockList);
        when(pointHistoryRepository.countByUserId(TEST_USER_ID)).thenReturn(6);

        Page<PointHistory> result = pointHistoryService.getPointHistoriesByUserId(TEST_USER_ID, 2, 5);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(6);
        verify(pointHistoryRepository, times(1)).findByUserId(TEST_USER_ID, 5, 5);
    }

    @Test
    @Order(7)
    void getPointHistoriesByUserId_noHistory_returnsEmptyPage() {
        when(pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 10)).thenReturn(List.of());
        when(pointHistoryRepository.countByUserId(TEST_USER_ID)).thenReturn(0);

        Page<PointHistory> result = pointHistoryService.getPointHistoriesByUserId(TEST_USER_ID, 1, 10);

        assertThat(result.getContent()).isEmpty();
        assertThat(result.getTotalCount()).isEqualTo(0);
    }

    @Test
    @Order(8)
    void getPointHistoriesByUserId_nullUserId_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> pointHistoryService.getPointHistoriesByUserId(null, 1, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("userId가 null 입니다.");

        verify(pointHistoryRepository, never()).findByUserId(any(), anyInt(), anyInt());
    }
}