package com.nhnacademy.shoppingmall.order.controller;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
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
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import com.nhnacademy.shoppingmall.user.service.impl.UserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RequestMapping(method = Method.GET, value = "/admin/order/list.do")
public class AdminOrderListController implements BaseController {

    private final OrderService orderService;

    public AdminOrderListController() {
        this.orderService = new OrderServiceImpl(
                new OrderRepositoryImpl(),
                new OrderDetailRepositoryImpl(),
                new UserServiceImpl(new UserRepositoryImpl()),
                new ProductServiceImpl(new ProductRepositoryImpl()),
                new PointHistoryRepositoryImpl());
    }
    
    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        String pageParm = req.getParameter("page");
        int page = 1;
        try {
            if (pageParm != null && !pageParm.isBlank()) {
                page = Integer.parseInt(pageParm);
            }
        } catch (NumberFormatException e) { page = 1; }
        if (page < 1) page = 1;
        int pageSize = 10;

        String searchType = req.getParameter("searchType");
        String keyword = req.getParameter("keyword");

        Page<Order> orders;
        
        if (keyword != null && !keyword.trim().isEmpty() && searchType != null) {
            orders = orderService.getAllOrderBySearch(searchType, keyword.trim(), page, pageSize);
        } else {
            orders = orderService.getAllOrder(page, pageSize);
        }

        long totalCount = orders.getTotalCount();
        int totalPages = (int) ((totalCount + pageSize - 1) / pageSize);

        if (totalPages > 0 && page > totalPages) {
            page = totalPages;
            if (keyword != null && !keyword.trim().isEmpty()) {
                orders = orderService.getAllOrderBySearch(searchType, keyword.trim(), page, pageSize);
            } else {
                orders = orderService.getAllOrder(page, pageSize);
            }
        }

        req.setAttribute("orderList", orders.getContent());
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("currentPage", page);
        req.setAttribute("searchType", searchType);
        req.setAttribute("keyword", keyword);
        
        return "admin/order/order_list";
    }
}