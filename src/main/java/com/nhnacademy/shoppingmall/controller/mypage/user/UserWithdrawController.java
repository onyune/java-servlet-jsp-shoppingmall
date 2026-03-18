//package com.nhnacademy.shoppingmall.controller.mypage.user;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx
//@RequestMapping(method = Method.POST, value = "/mypage/withdraw.do")
//public class UserWithdrawController implements BaseController {
//    @Inject
//    private UserService userService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession(false);
//        User user = (User) session.getAttribute("user");
//
//        String withdrawPassword = req.getParameter("withdraw_password");
//
//        if (!withdrawPassword.equals(user.getUserPassword())) {
//            req.setAttribute("withdrawErrorMessage", "비밀번호가 일치하지 않습니다.");
//            req.setAttribute("user", user);
//            return "shop/mypage/update_form";
//        }
//
//        userService.deleteUser(user.getUserId());
//        session.invalidate();
//        return "redirect:/index.do";
//    }
//}
