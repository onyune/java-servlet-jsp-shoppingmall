package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminPagesController {
    @Autowired
    private UserService userService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private ProductService productService;
    @Autowired
    private OrderService orderService;

    @GetMapping("index.do")
    public String pageController(Model model, HttpServletRequest req, HttpSession session){
        User user = (User) session.getAttribute("user");
        model.addAttribute("totalUserCount", userService.getTotalCount());
        model.addAttribute("totalProductCount", productService.getTotalCount());
        model.addAttribute("totalCategoryCount", categoryService.getTotalCount());
        model.addAttribute("totalOrderCount", orderService.getTotalCount());

        model.addAttribute("adminUser", user);
        return "admin/index";
    }
}
