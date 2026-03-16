package com.nhnacademy.shoppingmall.order.controller;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository_order.impl.OrderRepositoryImpl;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.impl.OrderDetailRepositoryImpl;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.impl.OrderDetailServiceImpl;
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
@RequestMapping(method = Method.GET, value = "/mypage/order/order_detail.do")
public class OrderDetailController implements BaseController {
    private final OrderDetailService orderDetailService;
    private final OrderService orderService;

    public OrderDetailController() {
        this.orderDetailService = new OrderDetailServiceImpl(new OrderDetailRepositoryImpl());
        this.orderService = new OrderServiceImpl(
                new OrderRepositoryImpl(),
                new OrderDetailRepositoryImpl(),
                new UserServiceImpl(new UserRepositoryImpl()),
                new ProductServiceImpl(new ProductRepositoryImpl()),
                new PointHistoryRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession(false);
        User loginUser = (User) session.getAttribute("user");

        if(loginUser == null){
            return "redirect:/login.do";
        }

        String orderIdStr = req.getParameter("order_id");
        if(orderIdStr==null || orderIdStr.isBlank()){
            return "redirect:/mypage/order/list.do";
        }
        Integer orderId = null;

        orderId = (orderIdStr != null && !orderIdStr.isBlank())
                ? Integer.parseInt(orderIdStr)
                : null;
        Order order = orderService.getOrder(orderId);

        if (order == null || !order.getUserId().equals(loginUser.getUserId())) {
            log.warn("잘못된 접근! User: {}, 시도한 OrderId: {}", loginUser.getUserId(), orderId);
            req.setAttribute("errorMessage", "본인의 주문 내역만 확인할 수 있습니다.");
            return "redirect:/mypage/order/list.do?error=unauthorized";
        }

        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;

        Page<CartItem> orderDetails = orderDetailService.getOrderDetail(orderId, page, pageSize);

        req.setAttribute("orderDetails", orderDetails.getContent());
        req.setAttribute("currentPage", page);
        req.setAttribute("pageSize", pageSize);
        req.setAttribute("totalPages", (orderDetails.getTotalCount() + pageSize - 1) / pageSize);

        return "mypage/order/order_detail";
    }
}
