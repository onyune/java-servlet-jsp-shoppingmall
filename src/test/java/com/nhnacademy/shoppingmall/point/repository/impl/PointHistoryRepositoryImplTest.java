package com.nhnacademy.shoppingmall.point.repository.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.domain.PointHistory.PointType;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PointHistoryRepositoryImplTest {

    static final String TEST_USER_ID = "pointTestUser";

    PointHistoryRepositoryImpl pointHistoryRepository;
    UserRepositoryImpl userRepository;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        pointHistoryRepository = new PointHistoryRepositoryImpl();
        userRepository = new UserRepositoryImpl();

        userRepository.save(new User(
                TEST_USER_ID, "포인트테스트유저", "password123", "19900101",
                User.Auth.ROLE_USER, 1000, LocalDateTime.now(), null
        ));
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private com.nhnacademy.shoppingmall.point.domain.PointHistory buildEarnHistory() {
        return new PointHistory(
                500,
                PointType.EARN,
                LocalDateTime.now(),
                TEST_USER_ID,
                null,
                "테스트 포인트 적립"
        );
    }

    private com.nhnacademy.shoppingmall.point.domain.PointHistory buildUseHistory() {
        return new PointHistory(
                200,
                PointType.USE,
                LocalDateTime.now(),
                TEST_USER_ID,
                null,
                "테스트 포인트 사용"
        );
    }

    @Test
    @Order(1)
    void save_earnHistory_success() {
        int result = pointHistoryRepository.save(buildEarnHistory());

        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(2)
    void save_useHistory_success() {
        int result = pointHistoryRepository.save(buildUseHistory());

        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(3)
    void findByUserId_success() {
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildUseHistory());

        List<PointHistory> result = pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result.size()).isEqualTo(2);
        assertThat(result).allMatch(h -> h.getUserId().equals(TEST_USER_ID));
    }

    @Test
    @Order(4)
    void findByUserId_checkPointType() {
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildUseHistory());

        List<PointHistory> result = pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 10);

        assertThat(result).anyMatch(h -> h.getPointType() == PointType.EARN);
        assertThat(result).anyMatch(h -> h.getPointType() == PointType.USE);
    }

    @Test
    @Order(5)
    void findByUserId_checkAmount() {
        pointHistoryRepository.save(buildEarnHistory());

        List<PointHistory> result = pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 10);

        assertThat(result).anyMatch(h -> h.getAmount() == 500);
    }

    @Test
    @Order(6)
    void findByUserId_noHistory_returnsEmptyList() {
        List<PointHistory> result = pointHistoryRepository.findByUserId("nonExistentUser_xyz", 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @Order(7)
    void findByUserId_paging_firstPage() {
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildEarnHistory());

        List<PointHistory> result = pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 2);

        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(2);
    }

    @Test
    @Order(8)
    void findByUserId_paging_secondPage() {
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildEarnHistory());

        List<PointHistory> result = pointHistoryRepository.findByUserId(TEST_USER_ID, 2, 2);

        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(1);
    }

    @Test
    @Order(9)
    void countByUserId_success() {
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildUseHistory());

        int count = pointHistoryRepository.countByUserId(TEST_USER_ID);

        assertThat(count).isEqualTo(2);
    }

    @Test
    @Order(10)
    void countByUserId_noHistory_returnsZero() {
        int count = pointHistoryRepository.countByUserId("nonExistentUser_xyz");

        assertThat(count).isEqualTo(0);
    }

    @Test
    @Order(11)
    void save_withOrderId_success() {
        PointHistory historyWithOrder = new PointHistory(
                1000,
                PointType.EARN,
                LocalDateTime.now(),
                TEST_USER_ID,
                999,
                "주문 적립 테스트"
        );

        int result = pointHistoryRepository.save(historyWithOrder);

        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(12)
    void findByUserId_orderedByCreatedAtDesc() {
        pointHistoryRepository.save(buildEarnHistory());
        pointHistoryRepository.save(buildUseHistory());

        List<PointHistory> result = pointHistoryRepository.findByUserId(TEST_USER_ID, 0, 10);

        for (int i = 0; i < result.size() - 1; i++) {
            assertThat(result.get(i).getCreatedAt())
                    .isAfterOrEqualTo(result.get(i + 1).getCreatedAt());
        }
    }
}