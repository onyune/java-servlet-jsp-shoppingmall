//package com.nhnacademy.shoppingmall.controller.order;
//
//import com.nhnacademy.shoppingmall.cart.CartItem;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.common.page.Page;
//import com.nhnacademy.shoppingmall.order.service.order_detail_service.OrderDetailService;
//import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx(readOnly = true)
//@RequestMapping(method = Method.GET, value = "/admin/order/order_detail.do")
//public class AdminOrderDetailController implements BaseController {
//    @Inject
//    private OrderDetailService orderDetailService;
//    @Inject
//    private  OrderService orderService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String orderIdStr = req.getParameter("order_id");
//        if(orderIdStr==null || orderIdStr.isBlank()){
//            return
//        }
//        Integer orderId = null;
//
//        orderId = (orderIdStr != null && !orderIdStr.isBlank())
//                ? Integer.parseInt(orderIdStr)
//                : null;
//
//        String pageParam = req.getParameter("page");
//        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
//        int pageSize = 10;
//
//        Page<CartItem> orderDetails = orderDetailService.getOrderDetail(orderId, page, pageSize);
//
//        req.setAttribute("orderDetails", orderDetails.getContent());
//        req.setAttribute("currentPage", page);
//        req.setAttribute("pageSize", pageSize);
//        req.setAttribute("totalPages", (orderDetails.getTotalCount() + pageSize - 1) / pageSize);
//
//        return "admin/order/order_detail";
//    }
//}
