//package com.nhnacademy.shoppingmall.controller.auth;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.point.domain.PointHistory;
//import com.nhnacademy.shoppingmall.thread.channel.RequestChannel;
//import com.nhnacademy.shoppingmall.thread.request.impl.PointChannelRequest;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.exception.UserAlreadyExistsException;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx
//@RequestMapping(method = Method.POST, value = "/signupAction.do")
//public class SignupController implements BaseController {
//    private final static String COMMENT = "회원가입";
//    @Inject
//    private UserService userService;
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String userId = req.getParameter("user_id");
//        String userPassword = req.getParameter("user_password");
//        String userBirth = req.getParameter("user_birth");
//        String userName = req.getParameter("user_name");
//
//        try{
//            User user = new User(userId, userName, userPassword, userBirth);
//            userService.saveUser(user);
//            RequestChannel requestChannel = (RequestChannel) req.getServletContext().getAttribute("requestChannel");
//            try {
//                requestChannel.addRequest(
//                        new PointChannelRequest(userId, 1000000, PointHistory.PointType.EARN, null, COMMENT)
//                );
//            } catch (InterruptedException e) {
//                log.error("포인트 적립 요청 실패", e);
//            }
//            log.info("회원가입 성공: {}", userId  );
//            return "redirect:/login.do";
//        } catch (UserAlreadyExistsException e) {
//            log.error("회원가입 실패: {}", e.getMessage());
//            req.setAttribute("errorMessage", e.getMessage());
//            return "shop/signup/signup_form";
//        }
//    }
//}
