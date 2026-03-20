package com.nhnacademy.shoppingmall.user.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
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
class UserServiceImplTest {

    @Mock
    UserRepository userRepository;

    @InjectMocks
    UserServiceImpl userService;

    static final String TEST_USER_ID = "testUser01";
    static final String TEST_USER_NAME = "테스트유저";
    static final String TEST_USER_PASSWORD = "pass1234";
    static final String TEST_USER_BIRTH = "19900101";

    private User buildUser() {
        return new User(
                TEST_USER_ID, TEST_USER_NAME, TEST_USER_PASSWORD, TEST_USER_BIRTH,
                User.Auth.ROLE_USER, 1000, LocalDateTime.now(), null
        );
    }



    @Test
    @Order(1)
    void getUser_success() {
        when(userRepository.findById(TEST_USER_ID)).thenReturn(Optional.of(buildUser()));

        User result = userService.getUser(TEST_USER_ID);

        assertThat(result).isNotNull();
        assertThat(result.getUserId()).isEqualTo(TEST_USER_ID);
        assertThat(result.getUserName()).isEqualTo(TEST_USER_NAME);
        verify(userRepository, times(1)).findById(TEST_USER_ID);
    }

    @Test
    @Order(2)
    void getUser_notFound_returnsNull() {
        when(userRepository.findById(TEST_USER_ID)).thenReturn(Optional.empty());

        User result = userService.getUser(TEST_USER_ID);

        assertThat(result).isNull();
        verify(userRepository, times(1)).findById(TEST_USER_ID);
    }


    @Test
    @Order(3)
    void getAllUserSummary_success() {
        List<User> mockList = List.of(buildUser());
        when(userRepository.findAllSummaryWithPaging(0, 10)).thenReturn(mockList);
        when(userRepository.count()).thenReturn(1);

        Page<User> result = userService.getAllUserSummary(1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(userRepository, times(1)).findAllSummaryWithPaging(0, 10);
        verify(userRepository, times(1)).count();
    }

    @Test
    @Order(4)
    void getAllUserSummary_secondPage_offsetCalculation() {
        List<User> mockList = List.of(buildUser());
        when(userRepository.findAllSummaryWithPaging(10, 10)).thenReturn(mockList);
        when(userRepository.count()).thenReturn(11);

        Page<User> result = userService.getAllUserSummary(2, 10);

        // page=2, pageSize=10 → offset=10 검증
        verify(userRepository, times(1)).findAllSummaryWithPaging(10, 10);
        assertThat(result.getTotalCount()).isEqualTo(11);
    }


    @Test
    @Order(5)
    void saveUser_success() {
        User user = buildUser();
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(0);
        when(userRepository.save(user)).thenReturn(1);

        assertThatCode(() -> userService.saveUser(user))
                .doesNotThrowAnyException();

        verify(userRepository, times(1)).countByUserId(TEST_USER_ID);
        verify(userRepository, times(1)).save(user);
    }

    @Test
    @Order(6)
    void saveUser_alreadyExists_throwsUserAlreadyExistsException() {
        User user = buildUser();
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(1);

        assertThatThrownBy(() -> userService.saveUser(user))
                .isInstanceOf(UserAlreadyExistsException.class);

        verify(userRepository, never()).save(any());
    }


    @Test
    @Order(7)
    void updateUser_success() {
        User user = buildUser();
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(1);
        when(userRepository.update(user)).thenReturn(1);

        assertThatCode(() -> userService.updateUser(user))
                .doesNotThrowAnyException();

        verify(userRepository, times(1)).countByUserId(TEST_USER_ID);
        verify(userRepository, times(1)).update(user);
    }

    @Test
    @Order(8)
    void updateUser_notFound_throwsUserNotFoundException() {
        User user = buildUser();
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(0);

        assertThatThrownBy(() -> userService.updateUser(user))
                .isInstanceOf(UserNotFoundException.class);

        verify(userRepository, never()).update(any());
    }


    @Test
    @Order(9)
    void deleteUser_success() {
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(1);
        when(userRepository.deleteByUserId(TEST_USER_ID)).thenReturn(1);

        assertThatCode(() -> userService.deleteUser(TEST_USER_ID))
                .doesNotThrowAnyException();

        verify(userRepository, times(1)).countByUserId(TEST_USER_ID);
        verify(userRepository, times(1)).deleteByUserId(TEST_USER_ID);
    }

    @Test
    @Order(10)
    void deleteUser_notFound_throwsUserNotFoundException() {
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(0);

        assertThatThrownBy(() -> userService.deleteUser(TEST_USER_ID))
                .isInstanceOf(UserNotFoundException.class);

        verify(userRepository, never()).deleteByUserId(any());
    }


    @Test
    @Order(11)
    void getTotalCount_success() {
        when(userRepository.count()).thenReturn(5);

        int result = userService.getTotalCount();

        assertThat(result).isEqualTo(5);
        verify(userRepository, times(1)).count();
    }


    @Test
    @Order(12)
    void doLogin_success() {
        User user = buildUser();
        when(userRepository.findByUserIdAndUserPassword(TEST_USER_ID, TEST_USER_PASSWORD))
                .thenReturn(Optional.of(user));
        when(userRepository.updateLatestLoginAtByUserId(eq(TEST_USER_ID), any(LocalDateTime.class)))
                .thenReturn(1);

        User result = userService.doLogin(TEST_USER_ID, TEST_USER_PASSWORD);

        assertThat(result).isNotNull();
        assertThat(result.getUserId()).isEqualTo(TEST_USER_ID);
        assertThat(result.getLatestLoginAt()).isNotNull();
        verify(userRepository, times(1)).findByUserIdAndUserPassword(TEST_USER_ID, TEST_USER_PASSWORD);
        verify(userRepository, times(1)).updateLatestLoginAtByUserId(eq(TEST_USER_ID), any(LocalDateTime.class));
    }

    @Test
    @Order(13)
    void doLogin_wrongPassword_throwsUserNotFoundException() {
        when(userRepository.findByUserIdAndUserPassword(TEST_USER_ID, "wrongPass"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.doLogin(TEST_USER_ID, "wrongPass"))
                .isInstanceOf(UserNotFoundException.class)
                .hasMessageContaining("아이디 또는 비밀번호가 일치하지 않습니다.");

        verify(userRepository, never()).updateLatestLoginAtByUserId(any(), any());
    }

    @Test
    @Order(14)
    void doLogin_wrongUserId_throwsUserNotFoundException() {
        when(userRepository.findByUserIdAndUserPassword("wrongId", TEST_USER_PASSWORD))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.doLogin("wrongId", TEST_USER_PASSWORD))
                .isInstanceOf(UserNotFoundException.class);

        verify(userRepository, never()).updateLatestLoginAtByUserId(any(), any());
    }


    @Test
    @Order(15)
    void earnPoint_success() {
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(1);
        when(userRepository.updatePointByUserId(TEST_USER_ID, 500)).thenReturn(1);

        assertThatCode(() -> userService.earnPoint(TEST_USER_ID, 500))
                .doesNotThrowAnyException();

        verify(userRepository, times(1)).updatePointByUserId(TEST_USER_ID, 500);
    }

    @Test
    @Order(16)
    void earnPoint_notFound_throwsUserNotFoundException() {
        when(userRepository.countByUserId(TEST_USER_ID)).thenReturn(0);

        assertThatThrownBy(() -> userService.earnPoint(TEST_USER_ID, 500))
                .isInstanceOf(UserNotFoundException.class);

        verify(userRepository, never()).updatePointByUserId(any(), anyInt());
    }



    @Test
    @Order(17)
    void usePoint_success() {
        User user = buildUser(); // point = 1000
        when(userRepository.findById(TEST_USER_ID)).thenReturn(Optional.of(user));
        when(userRepository.usePointByUserId(TEST_USER_ID, 500)).thenReturn(1);

        assertThatCode(() -> userService.usePoint(TEST_USER_ID, 500))
                .doesNotThrowAnyException();

        verify(userRepository, times(1)).usePointByUserId(TEST_USER_ID, 500);
    }

    @Test
    @Order(18)
    void usePoint_insufficientPoint_throwsIllegalArgumentException() {
        User user = buildUser(); // point = 1000

        when(userRepository.findById(TEST_USER_ID)).thenReturn(Optional.of(user));

        assertThatThrownBy(() -> userService.usePoint(TEST_USER_ID, 2000))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("포인트가 부족합니다.");

        verify(userRepository, never()).usePointByUserId(any(), anyInt());
    }

    @Test
    @Order(19)
    void usePoint_notFound_throwsUserNotFoundException() {
        when(userRepository.findById(TEST_USER_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> userService.usePoint(TEST_USER_ID, 500))
                .isInstanceOf(UserNotFoundException.class);

        verify(userRepository, never()).usePointByUserId(any(), anyInt());
    }

    @Test
    @Order(20)
    void usePoint_exactPoint_success() {
        User user = buildUser(); // point = 1000
        when(userRepository.findById(TEST_USER_ID)).thenReturn(Optional.of(user));
        when(userRepository.usePointByUserId(TEST_USER_ID, 1000)).thenReturn(1);

        assertThatCode(() -> userService.usePoint(TEST_USER_ID, 1000))
                .doesNotThrowAnyException();

        verify(userRepository, times(1)).usePointByUserId(TEST_USER_ID, 1000);
    }
}