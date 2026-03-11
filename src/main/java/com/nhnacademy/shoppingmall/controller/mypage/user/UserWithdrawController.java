package com.nhnacademy.shoppingmall.controller.mypage.user;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = Method.POST, value = "/mypage/withdraw.do")
public class UserWithdrawController implements BaseController {
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        String withdraw_password = req.getParameter("withdraw_password");

        try{
            if(withdraw_password.equals(user.getUserPassword())){
                userService.deleteUser(user.getUserId());
                session.invalidate();
            } else {
                req.setAttribute("withdrawErrorMessage", "비밀번호가 일치하지 않습니다.");
                req.setAttribute("user", user);
                return "shop/mypage/update_form";
            }
        } catch (Exception e) {
            log.error("유저 정보를 삭제 하는데 실패했습니다.", e);
            DbConnectionThreadLocal.setSqlError(true);
            req.setAttribute("withdrawErrorMessage", "회원 정보 삭제에 실패했습니다.");
            req.setAttribute("user", user);
            return "mypage/user/update_form";
        }
        return "redirect:/index.do";
    }
}
