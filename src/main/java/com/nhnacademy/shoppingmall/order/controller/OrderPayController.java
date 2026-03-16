package com.nhnacademy.shoppingmall.order.controller;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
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

import java.util.List;

@Slf4j
@RequestMapping(method = RequestMapping.Method.POST, value="/order/pay.do")
public class OrderPayController implements BaseController {
    private final OrderService orderService;

    public OrderPayController() {
        this.orderService = new OrderServiceImpl(
                new OrderRepositoryImpl(),
                new OrderDetailRepositoryImpl(),
                new UserServiceImpl(new UserRepositoryImpl()),
                new ProductServiceImpl(new ProductRepositoryImpl()),
                new PointHistoryRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession();

        User loginUser = (User) session.getAttribute("user");
        if(loginUser == null){
            log.warn("비로그인 사용자가 결제 시도함");
            return "redirect:/login.do";
        }
        String userId= loginUser.getUserId();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if(cart == null || cart.isEmpty()){
            req.setAttribute("errorMessage", "장바구니가 비어 있습니다.");
            return "shop/cart/cart_list";
        }

        String usedPointParm = req.getParameter("usedPoint");
        int usedPoint = (usedPointParm != null && !usedPointParm.isEmpty()) ? Integer.parseInt(usedPointParm) : 0;

        try{
            orderService.placeOrder(userId, cart, usedPoint);

            session.removeAttribute("cart");
            log.info("주문 성공! 장바구니 비워짐 User: {}", loginUser);
            return "redirect:/order/complete.do";
        }catch (Exception e){
            log.error("결제 실패: {}", e.getMessage());
            req.setAttribute("errorMessage", e.getMessage());
            return "shop/cart/cart_list";
        }
    }
}











