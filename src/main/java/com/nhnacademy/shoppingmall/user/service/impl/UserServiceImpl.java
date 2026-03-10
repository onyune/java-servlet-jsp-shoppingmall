package com.nhnacademy.shoppingmall.user.service.impl;

import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User getUser(String userId){
        //todo#4-1 회원조회
        return userRepository.findById(userId).orElse(null);
    }

    @Override
    public void saveUser(User user) {
        //todo#4-2 회원등록
        if(userRepository.countByUserId(user.getUserId()) > 0){
            throw new UserAlreadyExistsException("이미 존재하는 아이디입니다.");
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

    @Override
    public User doLogin(String userId, String userPassword) {
        //todo#4-5 로그인 구현, userId, userPassword로 일치하는 회원 조회
        User user = userRepository.findByUserIdAndUserPassword(userId, userPassword)
                .orElseThrow(() -> new UserNotFoundException("아이디 또는 비밀번호가 일치하지 않습니다."));
        LocalDateTime now = LocalDateTime.now();

        boolean isFirstLoginToday = false;

        if(user.getLatestLoginAt() == null){
            isFirstLoginToday=true;
        }else{
            if(!user.getLatestLoginAt().toLocalDate().isEqual(now.toLocalDate())){
                isFirstLoginToday=true;
            }
        }

        if(isFirstLoginToday){
            user.setUserPoint(user.getUserPoint()+10000);
            userRepository.update(user);
            //TODO#1000: 포인트 적립 기록도 해야함 pointHistoryRepository.save();
        }
        userRepository.updateLatestLoginAtByUserId(user.getUserId(), LocalDateTime.now());
        user.setLatestLoginAt(now);
        return user;
    }

}
