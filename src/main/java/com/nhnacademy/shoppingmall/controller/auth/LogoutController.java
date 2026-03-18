//package com.nhnacademy.shoppingmall.controller.auth;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@RequestMapping(method = RequestMapping.Method.GET, value = "/logout.do")
//public class LogoutController implements BaseController {
//    //todo#13-3 로그아웃 구현
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession(false);
//
//        if(session != null){
//            session.invalidate();
//            log.info("로그아웃 성공");
//        }
//
//        return "redirect:/index.do";
//    }
//}
