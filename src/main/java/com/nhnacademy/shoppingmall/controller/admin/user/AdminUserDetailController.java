//package com.nhnacademy.shoppingmall.controller.admin.user;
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
//
//@Tx(readOnly = true)
//@RequestMapping(method= Method.GET, value = "/admin/user/view.do")
//public class AdminUserDetailController implements BaseController {
//    @Inject
//    private UserService userService;
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String userId = req.getParameter("userId");
//        User user = userService.getUser(userId);
//        req.setAttribute("user", user);
//        return "admin/user/view";
//    }
//}
