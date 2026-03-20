package com.nhnacademy.shoppingmall.user.repository.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.user.domain.User;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserRepositoryImplTest {

    static final String TEST_USER_ID = "testUser_xyz";
    static final String TEST_USER_NAME = "테스트유저";
    static final String TEST_USER_PASSWORD = "pass1234";
    static final String TEST_USER_BIRTH = "19900101";

    UserRepositoryImpl userRepository;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        userRepository = new UserRepositoryImpl();
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private User buildUser() {
        return new User(
                TEST_USER_ID,
                TEST_USER_NAME,
                TEST_USER_PASSWORD,
                TEST_USER_BIRTH,
                User.Auth.ROLE_USER,
                0,
                LocalDateTime.now(),
                null
        );
    }

    private User buildUserWithPoint(int point) {
        return new User(
                TEST_USER_ID,
                TEST_USER_NAME,
                TEST_USER_PASSWORD,
                TEST_USER_BIRTH,
                User.Auth.ROLE_USER,
                point,
                LocalDateTime.now(),
                null
        );
    }


    @Test
    @Order(1)
    void save_success() {
        int result = userRepository.save(buildUser());

        assertThat(result).isEqualTo(1);
    }


    @Test
    @Order(2)
    void findById_success() {
        userRepository.save(buildUser());

        Optional<User> result = userRepository.findById(TEST_USER_ID);

        assertThat(result).isPresent();
        assertThat(result.get().getUserId()).isEqualTo(TEST_USER_ID);
        assertThat(result.get().getUserName()).isEqualTo(TEST_USER_NAME);
        assertThat(result.get().getUserBirth()).isEqualTo(TEST_USER_BIRTH);
        assertThat(result.get().getUserAuth()).isEqualTo(User.Auth.ROLE_USER);
    }

    @Test
    @Order(3)
    void findById_notFound_returnsEmpty() {
        Optional<User> result = userRepository.findById("nonExistentUser_xyz");

        assertThat(result).isEmpty();
    }


    @Test
    @Order(4)
    void findByUserIdAndUserPassword_success() {
        userRepository.save(buildUser());

        Optional<User> result = userRepository.findByUserIdAndUserPassword(TEST_USER_ID, TEST_USER_PASSWORD);

        assertThat(result).isPresent();
        assertThat(result.get().getUserId()).isEqualTo(TEST_USER_ID);
        assertThat(result.get().getUserName()).isEqualTo(TEST_USER_NAME);
    }

    @Test
    @Order(5)
    void findByUserIdAndUserPassword_wrongPassword_returnsEmpty() {
        userRepository.save(buildUser());

        Optional<User> result = userRepository.findByUserIdAndUserPassword(TEST_USER_ID, "wrongPassword");

        assertThat(result).isEmpty();
    }

    @Test
    @Order(6)
    void findByUserIdAndUserPassword_wrongUserId_returnsEmpty() {
        Optional<User> result = userRepository.findByUserIdAndUserPassword("nonExistentUser_xyz", TEST_USER_PASSWORD);

        assertThat(result).isEmpty();
    }


    @Test
    @Order(7)
    void findAllSummaryWithPaging_success() {
        userRepository.save(buildUser());

        List<User> result = userRepository.findAllSummaryWithPaging(0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).anyMatch(u -> u.getUserId().equals(TEST_USER_ID));
    }

    @Test
    @Order(8)
    void findAllSummaryWithPaging_offsetBeyondTotal_returnsEmpty() {
        List<User> result = userRepository.findAllSummaryWithPaging(99999, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @Order(9)
    void findAllSummaryWithPaging_summaryFieldsOnly() {
        userRepository.save(buildUser());

        List<User> result = userRepository.findAllSummaryWithPaging(0, 10);

        assertThat(result).anyMatch(u -> u.getUserId().equals(TEST_USER_ID));
        result.stream()
                .filter(u -> u.getUserId().equals(TEST_USER_ID))
                .forEach(u -> {
                    assertThat(u.getUserPassword()).isNull();
                    assertThat(u.getUserBirth()).isNull();
                });
    }


    @Test
    @Order(10)
    void update_success() {
        userRepository.save(buildUser());
        User updated = new User(
                TEST_USER_ID, "수정된이름", "newPass1234", "19991231",
                User.Auth.ROLE_USER, 0, LocalDateTime.now(), null
        );

        int result = userRepository.update(updated);

        assertThat(result).isEqualTo(1);
        Optional<User> found = userRepository.findById(TEST_USER_ID);
        assertThat(found).isPresent();
        assertThat(found.get().getUserName()).isEqualTo("수정된이름");
        assertThat(found.get().getUserPassword()).isEqualTo("newPass1234");
        assertThat(found.get().getUserBirth()).isEqualTo("19991231");
    }


    @Test
    @Order(11)
    void deleteByUserId_success() {
        userRepository.save(buildUser());

        int result = userRepository.deleteByUserId(TEST_USER_ID);

        assertThat(result).isEqualTo(1);
        assertThat(userRepository.findById(TEST_USER_ID)).isEmpty();
    }

    @Test
    @Order(12)
    void deleteByUserId_notExist_returnsZero() {
        int result = userRepository.deleteByUserId("nonExistentUser_xyz");

        assertThat(result).isEqualTo(0);
    }


    @Test
    @Order(13)
    void updateLatestLoginAtByUserId_success() {
        userRepository.save(buildUser());
        LocalDateTime loginTime = LocalDateTime.now();

        int result = userRepository.updateLatestLoginAtByUserId(TEST_USER_ID, loginTime);

        assertThat(result).isEqualTo(1);
    }


    @Test
    @Order(14)
    void updatePointByUserId_success() {
        userRepository.save(buildUser());

        int result = userRepository.updatePointByUserId(TEST_USER_ID, 500);

        assertThat(result).isEqualTo(1);
        Optional<User> found = userRepository.findById(TEST_USER_ID);
        assertThat(found.get().getUserPoint()).isEqualTo(500);
    }

    @Test
    @Order(15)
    void updatePointByUserId_negativePoint_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> userRepository.updatePointByUserId(TEST_USER_ID, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @Order(16)
    void updatePointByUserId_zeroPoint_success() {
        userRepository.save(buildUser());

        int result = userRepository.updatePointByUserId(TEST_USER_ID, 0);

        assertThat(result).isEqualTo(1);
    }



    @Test
    @Order(17)
    void usePointByUserId_success() {
        userRepository.save(buildUserWithPoint(1000));

        int result = userRepository.usePointByUserId(TEST_USER_ID, 500);

        assertThat(result).isEqualTo(1);
        Optional<User> found = userRepository.findById(TEST_USER_ID);
        assertThat(found.get().getUserPoint()).isEqualTo(500);
    }

    @Test
    @Order(18)
    void usePointByUserId_negativePoint_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> userRepository.usePointByUserId(TEST_USER_ID, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }



    @Test
    @Order(19)
    void countByUserId_exists_returnsOne() {
        userRepository.save(buildUser());

        int count = userRepository.countByUserId(TEST_USER_ID);

        assertThat(count).isEqualTo(1);
    }

    @Test
    @Order(20)
    void countByUserId_notExists_returnsZero() {
        int count = userRepository.countByUserId("nonExistentUser_xyz");

        assertThat(count).isEqualTo(0);
    }


    @Test
    @Order(21)
    void count_increasesAfterSave() {
        int before = userRepository.count();
        userRepository.save(buildUser());

        int after = userRepository.count();

        assertThat(after).isEqualTo(before + 1);
    }
}