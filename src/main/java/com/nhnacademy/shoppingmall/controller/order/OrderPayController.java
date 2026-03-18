//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.cart.CartItem;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.exception.OutOfStockException;
//import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.util.List;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx
//@RequestMapping(method = RequestMapping.Method.POST, value = "/order/pay.do")
//public class OrderPayController implements BaseController {
//    @Inject
//    private OrderService orderService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession();
//
//        User loginUser = (User) session.getAttribute("user");
//
//        String userId = loginUser.getUserId();
//        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
//
//        if (cart == null || cart.isEmpty()) {
//            req.setAttribute("errorMessage", "장바구니가 비어 있습니다.");
//            return "shop/cart/cart_list";
//        }
//
//        String usedPointParm = req.getParameter("usedPoint");
//        int usedPoint = (usedPointParm != null && !usedPointParm.isEmpty()) ? Integer.parseInt(usedPointParm) : 0;
//
//        try{
//            orderService.placeOrder(userId, cart, usedPoint);
//
//        } catch (OutOfStockException e) {
//            req.setAttribute("errorMessage",  e.getMessage());
//            return "shop/cart/cart_list";
//        }
//
//
//        session.removeAttribute("cart");
//        log.info("주문 성공! 장바구니 비워짐 User: {}", loginUser);
//        return "redirect:/order/complete.do";
//
//    }
//}
//
//
//
//
//
//
//
//
//
//
//
