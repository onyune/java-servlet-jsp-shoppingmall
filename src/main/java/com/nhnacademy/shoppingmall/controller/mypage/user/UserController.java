package com.nhnacademy.shoppingmall.controller.mypage.user;

import com.nhnacademy.shoppingmall.user.domain.User;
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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/mypage")
@Slf4j
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/info.do")
    public String userModifyForm(Model model, HttpSession session){
        User user = (User) session.getAttribute("user");

        model.addAttribute("user", user);
        return "mypage/user/update_form";
    }

    @PostMapping("/withdraw.do")
    public String userWithDraw(Model model, HttpSession session,
                               @RequestParam("withdraw_password") String withdrawPassword ){
        User user = (User) session.getAttribute("user");

        if (!withdrawPassword.equals(user.getUserPassword())) {
            model.addAttribute("withdrawErrorMessage", "비밀번호가 일치하지 않습니다.");
            model.addAttribute("user", user);
            return "shop/mypage/update_form";
        }

        userService.deleteUser(user.getUserId());
        session.invalidate();
        return "redirect:/index.do";
    }

    @PostMapping("/update.do")
    public String userModify(Model model, HttpServletRequest req, HttpSession session,
                             @RequestParam("current_password") String currentPassword,
                             @RequestParam("user_name") String userName,
                             @RequestParam("new_password") String newPassword,
                             @RequestParam("user_birth") String userBirth){
        session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        try{
            userService.doLogin(user.getUserId(), currentPassword);
        }catch (UserNotFoundException e){
            model.addAttribute("errorMessage", "현재 비밀번호가 일치하지 않습니다.");
            model.addAttribute("user", user);
            return "mypage/user/update_form";
        }

        String finalPassword = (newPassword == null || newPassword.isBlank())
                ? user.getUserPassword()
                : newPassword;

        try{
            User newUser = new User(user.getUserId(), userName, finalPassword,userBirth,
                    user.getUserAuth(), user.getUserPoint(), user.getCreatedAt(), user.getLatestLoginAt());
            userService.updateUser(newUser);
            User updateUser = userService.getUser(newUser.getUserId());
            req.getSession(false).setAttribute("user", updateUser);

        } catch (UserNotFoundException e) {
            log.error("유저 정보를 업데이트 하는데 실패했습니다.", e);
            model.addAttribute("errorMessage", "회원 정보 수정에 실패했습니다.");
            model.addAttribute("user", user);
            return "mypage/user/update_form";
        }
        return "redirect:/mypage/index.do";
    }

}
