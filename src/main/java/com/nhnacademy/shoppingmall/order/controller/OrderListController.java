package com.nhnacademy.shoppingmall.order.controller;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository_order.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.order.service.order_service.impl.OrderServiceImpl;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
@RequestMapping(method = RequestMapping.Method.GET, value = "/mypage/order/list.do")
public class OrderListController implements BaseController {
    private final OrderService orderService;

    public OrderListController() {
        this.orderService = new OrderServiceImpl(
                new OrderRepositoryImpl(),
                new OrderDetailRepositoryImpl(),
                new UserServiceImpl(new UserRepositoryImpl()),
                new ProductServiceImpl(new ProductRepositoryImpl()));
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession();

        User loginUser = (User) session.getAttribute("user");
        if(loginUser == null){
            return "redirect:/login.do";
        }

        String pageParm = req.getParameter("page");
        int page = (pageParm == null) ? 1: Integer.parseInt(pageParm);
        int pageSize = 10;

        List<Order> orderList = orderService.getOrderList(loginUser.getUserId(), page, pageSize);

        int totalCount = orderService.getTotalCount(loginUser.getUserId());
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);


        req.setAttribute("orderList", orderList);
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("currentPage", page);
        return "shop/mypage/order_list";
    }
}
