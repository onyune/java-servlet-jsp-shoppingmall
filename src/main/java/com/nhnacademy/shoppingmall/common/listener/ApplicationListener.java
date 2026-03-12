package com.nhnacademy.shoppingmall.common.listener;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.annotation.WebListener;
import lombok.extern.slf4j.Slf4j;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

import java.time.LocalDateTime;

@Slf4j
@WebListener
public class ApplicationListener implements ServletContextListener {
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        //todo#12 application 시작시 테스트 계정인 admin,user 등록합니다. 만약 존재하면 등록하지 않습니다.
        log.info("쇼핑몰 애플리케이션 시작 ! 테스트 계정 세팅을 준비합니다...");
        DbConnectionThreadLocal.initialize();
        try{
            if(userService.getUser("admin") == null){
                User admin = new User("admin", "관리자", "12345", "20020428", User.Auth.ROLE_ADMIN, 1_000_000, LocalDateTime.now(), null);

                userService.saveUser(admin);
                log.info("admin 계정이 성공적으로 등록되었습니다.");
            }
            if(userService.getUser("user") == null){
                User normalUser = new User("user", "유저", "12345", "20020428", User.Auth.ROLE_USER, 1_000_000, LocalDateTime.now(), null);
                userService.saveUser(normalUser);
                log.info("user 계정이 등록되었습니다.");
            }
        }catch (Exception e){
            log.error("테스트 계정 등록 중 에러 발생 : {}", e.getMessage(), e);
        }finally {
            DbConnectionThreadLocal.reset();
        }

    }
}
