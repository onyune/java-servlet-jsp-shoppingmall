package com.nhnacademy.shoppingmall.common.listner;

import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import java.time.LocalDateTime;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

@Slf4j
@WebListener
public class ApplicationListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        log.info("쇼핑몰 애플리케이션 시작 ! 테스트 계정 세팅을 준비합니다...");

        WebApplicationContext ctx = WebApplicationContextUtils
                .getWebApplicationContext(sce.getServletContext());

        if (ctx == null) {
            log.error("Spring WebApplicationContext를 찾을 수 없습니다.");
            return;
        }

        UserService userService = ctx.getBean(UserService.class);

        try {
            if (userService.getUser("admin") == null) {
                User admin = new User("admin", "관리자", "12345", "20020428",
                        User.Auth.ROLE_ADMIN, 1_000_000, LocalDateTime.now(), null);
                userService.saveUser(admin);
                log.info("admin 계정이 성공적으로 등록되었습니다.");
            }
            if (userService.getUser("user") == null) {
                User normalUser = new User("user", "유저", "12345", "20020428",
                        User.Auth.ROLE_USER, 1_000_000, LocalDateTime.now(), null);
                userService.saveUser(normalUser);
                log.info("user 계정이 등록되었습니다.");
            }
        } catch (Exception e) {
            log.error("테스트 계정 등록 중 에러 발생 : {}", e.getMessage(), e);
        }

    }
}