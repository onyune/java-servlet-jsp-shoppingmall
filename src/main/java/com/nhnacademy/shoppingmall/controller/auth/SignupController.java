package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.domain.User.Auth;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDateTime;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = Method.POST, value = "/signupAction.do")
public class SignupController implements BaseController {
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());
    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        String userId = req.getParameter("user_id");
        String userPassword = req.getParameter("user_password");
        String userBirth = req.getParameter("user_birth");
        String userName = req.getParameter("user_name");

        try{
            User user = new User(userId, userName, userPassword, userBirth);
            userService.saveUser(user);
            log.info("회원가입 성공: {}", userId  );
            return "redirect:/login.do";
        } catch (Exception e) {
            log.error("회원가입 실패: {}", e.getMessage());
            req.setAttribute("errorMessage", "회원가입 중 오류 발생");
            return "/shop/signup/singup_form";
        }
    }
}
