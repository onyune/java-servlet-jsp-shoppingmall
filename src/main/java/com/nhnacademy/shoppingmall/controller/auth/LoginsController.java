package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.impl.PointChannelRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.time.LocalDate;

@Controller
@Slf4j
public class LoginsController {
    private final static String SIGNUP_COMMENT = "회원가입";
    private final static String DAY_POINT_COMMENT= "일일 포인트 지급";
    @Autowired
    private UserService userService;

    @GetMapping("/login.do")
    public String loginGet(HttpSession session){
        if(session != null && session.getAttribute("user") != null){
            return "redirect:/index.do";
        }

        return "shop/login/login_form";
    }

    @GetMapping("/logout.do")
    public String logoutGet(HttpSession session){

        if(session != null){
            session.invalidate();
            log.info("로그아웃 성공");
        }
        return "redirect:/index.do";
    }

    @GetMapping("/signup.do")
    public String signUp(){
        return "/shop/signup/signup_form";
    }

    @PostMapping("/loginAction.do")
    public String loginPost(Model model, HttpServletRequest req, HttpSession session,
                            @RequestParam("user_id") String userId,
                            @RequestParam("user_password") String userPassword){

        try {
            User beforeLogin = userService.getUser(userId);
            boolean isFirstLoginToday = beforeLogin != null && (
                    beforeLogin.getLatestLoginAt() == null ||
                            !beforeLogin.getLatestLoginAt().toLocalDate().isEqual(LocalDate.now())
            );
            User user = userService.doLogin(userId, userPassword);

            if (isFirstLoginToday) {
                RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
                try {
                    requestChannel.addRequest(
                            new PointChannelRequest(userId, 10000, PointHistory.PointType.EARN, null, DAY_POINT_COMMENT)
                    );
                } catch (InterruptedException e) {
                    log.error("포인트 적립 요청 실패", e);
                }
            }

            session.setMaxInactiveInterval(60 * 60);
            session.setAttribute("user", user);
            log.info("로그인 성공 아아디: {}, 세션 유지시간 : {}초", userId, session.getMaxInactiveInterval());

            return "redirect:/index.do";

        } catch (UserNotFoundException e) {
            log.error("로그인 실패: {}", e.getMessage());
            model.addAttribute("errorMessage", "아이디 또는 비밀번호가 일치하지 않습니다.");
            return "shop/login/login_form";
        }
    }

    @PostMapping("/signupAction.do")
    public String signUpAction(Model model, HttpServletRequest req,
                               @RequestParam("user_id") String userId,
                               @RequestParam("user_password") String userPassword,
                               @RequestParam("user_birth") String userBirth,
                               @RequestParam("user_name") String userName){

        try{
            User user = new User(userId, userName, userPassword, userBirth);
            userService.saveUser(user);
            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
            try {
                requestChannel.addRequest(
                        new PointChannelRequest(userId, 1000000, PointHistory.PointType.EARN, null, SIGNUP_COMMENT)
                );
            } catch (InterruptedException e) {
                log.error("포인트 적립 요청 실패", e);
            }
            log.info("회원가입 성공: {}", userId  );
            return "redirect:/login.do";
        } catch (UserAlreadyExistsException e) {
            log.error("회원가입 실패: {}", e.getMessage());
            model.addAttribute("errorMessage", e.getMessage());
            return "shop/signup/signup_form";
        }
    }

}




















