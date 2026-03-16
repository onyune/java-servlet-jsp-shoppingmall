package com.nhnacademy.shoppingmall.order.controller;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository_order.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.order.service.order_service.impl.OrderServiceImpl;
import com.nhnacademy.shoppingmall.point.repository.impl.PointHistoryRepositoryImpl;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = RequestMapping.Method.GET, value = "/mypage/order/list.do")
public class OrderListController implements BaseController {
    private final OrderService orderService;

    public OrderListController() {
        this.orderService = new OrderServiceImpl(
                new OrderRepositoryImpl(),
                new OrderDetailRepositoryImpl(),
                new UserServiceImpl(new UserRepositoryImpl()),
                new ProductServiceImpl(new ProductRepositoryImpl()),
                new PointHistoryRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        try{
            HttpSession session = req.getSession();

            User loginUser = (User) session.getAttribute("user");
            if(loginUser == null){
                return "redirect:/login.do";
            }

            String pageParm = req.getParameter("page");
            int page = (pageParm == null) ? 1: Integer.parseInt(pageParm);
            int pageSize = 10;

            Page<Order> orders = orderService.getOrderList(loginUser.getUserId(), page, pageSize);
            long totalCount = orders.getTotalCount();
            int totalPages = (int) Math.ceil((double) totalCount / pageSize);


            req.setAttribute("orderList", orders.getContent());
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("currentPage", page);

            return "mypage/order/order_list";
        } catch (Exception e) {
            req.setAttribute("errorMessage", "서버 에러가 발생했습니다: " + e.getMessage());
            return "mypage/order/order_list";
        }

    }
}
