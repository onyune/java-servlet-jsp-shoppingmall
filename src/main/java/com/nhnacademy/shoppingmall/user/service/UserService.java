package com.nhnacademy.shoppingmall.user.service;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;

public interface UserService {

    User getUser(String userId);

    Page<User> getAllUserSummary(int page, int pageSize) ;

    void saveUser(User user);

    void updateUser(User user);

    void deleteUser(String userId);

    int getTotalCount();

    User doLogin(String userId, String userPassword);

    void earnPoint(String userId, int point);   // 적립
    void usePoint(String userId, int point);    // 사용
}
