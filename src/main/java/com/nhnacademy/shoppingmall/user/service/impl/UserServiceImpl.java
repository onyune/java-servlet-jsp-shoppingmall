package com.nhnacademy.shoppingmall.user.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import com.nhnacademy.shoppingmall.user.service.UserService;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Transactional(readOnly = true)
    @Override
    public User getUser(String userId){
        //todo#4-1 회원조회
        return userRepository.findById(userId).orElse(null);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<User> getAllUserSummary(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<User> users = userRepository.findAllSummaryWithPaging(offset, pageSize);
        int totalCount = userRepository.count();
        return new Page<>(users, totalCount);
    }

    @Override
    public void saveUser(User user) {
        //todo#4-2 회원등록
        if(userRepository.countByUserId(user.getUserId()) > 0){
            throw new UserAlreadyExistsException(user.getUserId());
        }
        userRepository.save(user);
    }

    @Override
    public void updateUser(User user) {
        //todo#4-3 회원수정
        if(userRepository.countByUserId(user.getUserId()) == 0){
            throw new UserNotFoundException("수정할 회원을 찾을 수 없습니다. " + user.getUserId());
        }
        userRepository.update(user);
    }

    @Override
    public void deleteUser(String userId) {
        //todo#4-4 회원삭제
        if(userRepository.countByUserId(userId) == 0){
            throw new UserNotFoundException("삭제할 회원을 찾을 수 없습니다. " + userId);
        }

        userRepository.deleteByUserId(userId);
    }

    @Transactional(readOnly = true)
    @Override
    public int getTotalCount() {
        return userRepository.count();
    }

    @Override
    public User doLogin(String userId, String userPassword) {
        //todo#4-5 로그인 구현, userId, userPassword로 일치하는 회원 조회
        User user = userRepository.findByUserIdAndUserPassword(userId, userPassword)
                .orElseThrow(() -> new UserNotFoundException("아이디 또는 비밀번호가 일치하지 않습니다."));
        LocalDateTime now = LocalDateTime.now();

        userRepository.updateLatestLoginAtByUserId(user.getUserId(), LocalDateTime.now());
        user.setLatestLoginAt(now);
        return user;
    }

    @Transactional(readOnly = true)
    @Override
    public void earnPoint(String userId, int point) {
        if (userRepository.countByUserId(userId) == 0) {
            throw new UserNotFoundException(userId);
        }
        userRepository.updatePointByUserId(userId, point);
    }

    @Override
    public void usePoint(String userId, int point) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException(userId));
        if (user.getUserPoint() < point) {
            throw new IllegalArgumentException("포인트가 부족합니다.");
        }
        userRepository.usePointByUserId(userId, point);
    }
}
