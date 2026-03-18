package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/admin/user")
public class AdminUserController {
    @Autowired
    private UserService userService;

    @GetMapping("view.do")
    public String userDetail(Model model, @RequestParam("userId") String userId){
        User user = userService.getUser(userId);
        model.addAttribute("user", user);
        return "admin/user/view";
    }

    @GetMapping("list.do")
    public String userList(Model model, HttpServletRequest req,
                           @RequestParam(value = "page", defaultValue = "1") int page){
        int pageSize = 10;

        Page<User> users = userService.getAllUserSummary(page, pageSize);
        model.addAttribute("users", users);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);

        return "admin/user/list";
    }
}
