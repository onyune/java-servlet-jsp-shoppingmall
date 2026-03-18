//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.common.page.Page;
//import com.nhnacademy.shoppingmall.order.domain.Order;
//import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx(readOnly = true)
//@RequestMapping(method = RequestMapping.Method.GET, value = "/mypage/order/list.do")
//public class OrderListController implements BaseController {
//    @Inject
//    private OrderService orderService;
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        try{
//            HttpSession session = req.getSession();
//
//            User loginUser = (User) session.getAttribute("user");
//
//            String pageParm = req.getParameter("page");
//            int page = (pageParm == null) ? 1: Integer.parseInt(pageParm);
//            int pageSize = 10;
//
//            Page<Order> orders = orderService.getOrderList(loginUser.getUserId(), page, pageSize);
//            long totalCount = orders.getTotalCount();
//            int totalPages = (int) Math.ceil((double) totalCount / pageSize);
//
//
//            req.setAttribute("orderList", orders.getContent());
//            req.setAttribute("totalPages", totalPages);
//            req.setAttribute("currentPage", page);
//
//            return "mypage/order/order_list";
//        } catch (Exception e) {
//            req.setAttribute("errorMessage", "서버 에러가 발생했습니다: " + e.getMessage());
//            return "mypage/order/order_list";
//        }
//
//    }
//}
