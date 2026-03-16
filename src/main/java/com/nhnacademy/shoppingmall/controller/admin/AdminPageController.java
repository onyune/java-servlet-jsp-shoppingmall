package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.categories.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.order.repository_order.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.order.service.order_service.impl.OrderServiceImpl;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.UserService;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = Method.GET, value = "/admin/index.do")
public class AdminPageController implements BaseController {
    private final UserService  userService;
    private final CategoryService categoryService;
    private final ProductService productService;
    private final OrderService orderService;

    public AdminPageController() {
        this.userService = new UserServiceImpl(new UserRepositoryImpl());
        this.categoryService = new CategoryServiceImpl(new CategoryRepositoryImpl());
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
        this.orderService = new OrderServiceImpl(new OrderRepositoryImpl(),new OrderDetailRepositoryImpl(), userService, productService, new PointHistoryRepositoryImpl());

    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");
        req.setAttribute("totalUserCount", userService.getTotalCount());

        //TODO#1001: 상품 및 카테고리 개수 채우기
        req.setAttribute("totalProductCount", productService.getTotalCount());
        req.setAttribute("totalCategoryCount", categoryService.getTotalCount());
        req.setAttribute("totalOrderCount", orderService.getTotalCount());

        req.setAttribute("adminUser", user);
        return "admin/index";
    }
}
