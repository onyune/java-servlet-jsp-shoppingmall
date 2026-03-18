package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.cart.CartItem;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/order")
public class AdminOrderController {
    private final OrderDetailService orderDetailService;
    private final OrderService orderService;

    @GetMapping("/list.do")
    public String orderList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(required = false) String searchType,
            @RequestParam(required = false) String keyword,
            Model model){
        int pageSize = 10;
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

        model.addAttribute("orderList", orders.getContent());
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("currentPage", page);
        model.addAttribute("searchType", searchType);
        model.addAttribute("keyword", keyword);

        return "admin/order/order_list";
    }


    @GetMapping("/order_detail.do")
    public String orderDetail(Model model,
                              @RequestParam(value = "order_id",required = false) Integer orderId,
                              @RequestParam(defaultValue = "1") int page){
        if(orderId == null){
            return "redirect:/mypage/order/list.do";
        }
        int pageSize = 10;
        Page<CartItem> orderDetails = orderDetailService.getOrderDetail(orderId, page, pageSize);

        model.addAttribute("orderDetails", orderDetails.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPages", (orderDetails.getTotalCount() + pageSize - 1) / pageSize);

        return "admin/order/order_detail";
    }
}
