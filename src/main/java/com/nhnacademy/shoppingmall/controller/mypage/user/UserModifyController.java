package com.nhnacademy.shoppingmall.controller.mypage.user;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = Method.POST, value = "/mypage/update.do")
public class UserModifyController implements BaseController {
    private final UserService userService = new UserServiceImpl(new UserRepositoryImpl());
    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        String currentPassword = req.getParameter("current_password");
        try{
            userService.doLogin(user.getUserId(), currentPassword);
        }catch (UserNotFoundException e){
            req.setAttribute("errorMessage", "현재 비밀번호가 일치하지 않습니다.");
            req.setAttribute("user", user);
            return "mypage/user/update_form";
        }

        String userName = req.getParameter("user_name");
        String newPassword = req.getParameter("new_password");
        String finalPassword = (newPassword == null || newPassword.isBlank())
                ? user.getUserPassword()
                : newPassword;
        String userBirth = req.getParameter("user_birth");

        try{
            User newUser = new User(user.getUserId(), userName, finalPassword,userBirth,
                    user.getUserAuth(), user.getUserPoint(), user.getCreatedAt(), user.getLatestLoginAt());
            userService.updateUser(newUser);
            User updateUser = userService.getUser(newUser.getUserId());
            req.getSession(false).setAttribute("user", updateUser);

        } catch (Exception e) {
            log.error("유저 정보를 업데이트 하는데 실패했습니다.", e);
            DbConnectionThreadLocal.setSqlError(true);
            req.setAttribute("errorMessage", "회원 정보 수정에 실패했습니다.");
            req.setAttribute("user", user);
            return "mypage/user/update_form";
        }
        return "redirect:/mypage/index.do";
    }
}
