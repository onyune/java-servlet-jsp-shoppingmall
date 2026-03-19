package com.nhnacademy.shoppingmall.controller;

import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.address.service.AddressService;
import com.nhnacademy.shoppingmall.cart.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.exception.NotEnoughPointException;
import com.nhnacademy.shoppingmall.order.exception.OutOfStockException;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import com.nhnacademy.shoppingmall.user.domain.User;
import jakarta.servlet.http.HttpSession;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Slf4j
@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderDetailService orderDetailService;
    private final OrderService orderService;
    private final AddressService addressService;

    @GetMapping("/order/complete.do")
    public String orderComplete(){
        return "mypage/order/order_complete";
    }


    @GetMapping("/mypage/order/order_detail.do")
    public String orderDetail(HttpSession session,
                              @RequestParam(defaultValue = "1") int page,
                              @RequestParam(value = "order_id", required = false) Integer orderId,
                              Model model){
        if(orderId == null){
            return "redirect:/mypage/order/list.do";
        }
        User loginUser = (User) session.getAttribute("user");
        Order order = orderService.getOrder(orderId);

        if (order == null || !order.getUserId().equals(loginUser.getUserId())) {
            log.warn("잘못된 접근! User: {}, 시도한 OrderId: {}", loginUser.getUserId(), orderId);
            model.addAttribute("errorMessage", "본인의 주문 내역만 확인할 수 있습니다.");
            return "redirect:/mypage/order/list.do?error=unauthorized";
        }

        int pageSize = 10;

        Page<CartItem> orderDetails = orderDetailService.getOrderDetail(orderId, page, 10);

        model.addAttribute("orderDetails", orderDetails.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPages", (orderDetails.getTotalCount() + pageSize - 1) / pageSize);

        return "mypage/order/order_detail";
    }

    @GetMapping("/mypage/order/list.do")
    public String orderList(HttpSession session,
                            @RequestParam(defaultValue = "1") int page,
                            @RequestParam(value = "order_id", required = false) Integer orderId,
                            Model model){
        try{
            User loginUser = (User) session.getAttribute("user");
            int pageSize = 10;

            Page<Order> orders = orderService.getOrderList(loginUser.getUserId(), page, pageSize);
            long totalCount = orders.getTotalCount();
            int totalPages = (int) Math.ceil((double) totalCount / pageSize);


            model.addAttribute("orderList", orders.getContent());
            model.addAttribute("totalPages", totalPages);
            model.addAttribute("currentPage", page);

            return "mypage/order/order_list";
        }catch (Exception e) {
            model.addAttribute("errorMessage", "서버 에러가 발생했습니다: " + e.getMessage());
            return "mypage/order/order_list";
        }
    }

    @PostMapping("/order/pay.do")
    public String orderPay(HttpSession session,
                           @RequestParam("usedPoint") Integer usedPoint,
                           Model model){

        User loginUser = (User) session.getAttribute("user");

        String userId = loginUser.getUserId();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            model.addAttribute("errorMessage", "장바구니가 비어 있습니다.");
            return "shop/cart/cart_list";
        }

        try{
            orderService.placeOrder(userId, cart, usedPoint);
        } catch (OutOfStockException e) {
            model.addAttribute("errorMessage",  e.getMessage());
            return "shop/cart/cart_list";
        }catch (NotEnoughPointException e){
            model.addAttribute("errorMessage", "잔여 포인트가 부족합니다.");
            return "shop/cart/cart_list";
        }


        session.removeAttribute("cart");
        log.info("주문 성공! 장바구니 비워짐 User: {}", loginUser);
        return "redirect:/order/complete.do";
    }

    @GetMapping("/order/form")
    public String orderForm(HttpSession session, Model model){
        User loginUser = (User) session.getAttribute("user");

        List<Address> addresses = addressService.getAddressesByUserId(loginUser.getUserId());

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        int totalPrice = cart.stream()
                .mapToInt(item -> item.getProductPrice() * item.getQuantity()).sum();

        model.addAttribute("cart",cart);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("userPoint", loginUser.getUserPoint());
        model.addAttribute("addresses", addresses);
        model.addAttribute("canOrder", loginUser.getUserPoint() >= totalPrice);
        return "shop/order/order_form";
    }
}
