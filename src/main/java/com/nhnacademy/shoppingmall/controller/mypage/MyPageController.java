package com.nhnacademy.shoppingmall.controller.mypage;

import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
import com.nhnacademy.shoppingmall.controller.BaseController;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Slf4j
//@Tx(readOnly = true)
@Controller
public class MyPageController {
    @Autowired
    private UserService userService;

    @GetMapping( "/mypage/index.do")
    public String myPage(Model model, HttpSession session){
        User user = (User) session.getAttribute("user");
        User refreshUser = userService.getUser(user.getUserId() );
        model.addAttribute("user", refreshUser);
        return "mypage/index";
    }

}