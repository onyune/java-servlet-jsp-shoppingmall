package com.nhnacademy.shoppingmall.order.controller;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.impl.OrderDetailServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequestMapping(method = Method.GET, value = "/mypage/order/order_detail.do")
public class OrderDetailController implements BaseController {
    private final OrderDetailService orderDetailService;

    public OrderDetailController() {
        this.orderDetailService = new OrderDetailServiceImpl(new OrderDetailRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {

        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;

        String orderIdStr = req.getParameter("order_id");
        Integer orderId = null;

        orderId = (orderIdStr != null && !orderIdStr.isBlank())
                ? Integer.parseInt(orderIdStr)
                : null;

        Page<CartItem> orderDetails = orderDetailService.getOrderDetail(orderId, page, pageSize);

        req.setAttribute("orderDetails", orderDetails.getContent());
        req.setAttribute("currentPage", page);
        req.setAttribute("pageSize", pageSize);
        req.setAttribute("totalPages", (orderDetails.getTotalCount() + pageSize - 1) / pageSize);

        return "mypage/order/order_detail";
    }
}
