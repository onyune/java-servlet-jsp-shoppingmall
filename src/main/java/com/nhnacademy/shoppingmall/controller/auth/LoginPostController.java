package com.nhnacademy.shoppingmall.controller.auth;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
import com.nhnacademy.shoppingmall.thread.request.impl.PointChannelRequest;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import lombok.extern.slf4j.Slf4j;

import javax.transaction.Transactional;

@Transactional
@Slf4j
@RequestMapping(method = RequestMapping.Method.POST, value = "/loginAction.do")
public class LoginPostController implements BaseController {
    private final static String COMMENT = "일일 포인트 지급";

    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        //todo#13-2 로그인 구현, session은 60분동안 유지됩니다.

        String userId = req.getParameter("user_id");
        String userPassword = req.getParameter("user_password");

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
                            new PointChannelRequest(userId, 10000, PointHistory.PointType.EARN, null, COMMENT)
                    );
                } catch (InterruptedException e) {
                    log.error("포인트 적립 요청 실패", e);
                }
            }

            HttpSession session = req.getSession(true);

            session.setMaxInactiveInterval(60 * 60);
            session.setAttribute("user", user);
            log.info("로그인 성공 아아디: {}, 세션 유지시간 : {}초", userId, session.getMaxInactiveInterval());

            return "redirect:/index.do";

        } catch (Exception e) {
            log.error("로그인 실패: {}", e.getMessage());
        }
        req.setAttribute("errorMessage", "아이디 또는 비밀번호가 일치하지 않습니다.");
        return "shop/login/login_form";
    }
}
