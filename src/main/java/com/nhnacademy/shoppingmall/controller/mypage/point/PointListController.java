package com.nhnacademy.shoppingmall.controller.mypage.point;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.service.PointHistoryService;
import com.nhnacademy.shoppingmall.user.domain.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
// @Tx(readOnly = true)
@Controller
public class PointListController {
    @Autowired
    private PointHistoryService pointHistoryService;

    @GetMapping("/mypage/point/list.do")
    public String pointList(Model model, HttpServletRequest req, HttpSession session,
                            @RequestParam(value = "page", defaultValue = "1") int page){
        session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        int pageSize = 10;

        Page<PointHistory> pointHistories = pointHistoryService.getPointHistoriesByUserId(user.getUserId(), page, pageSize);

        model.addAttribute("pointHistories", pointHistories);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);
        return "mypage/point/list";
    }

}
