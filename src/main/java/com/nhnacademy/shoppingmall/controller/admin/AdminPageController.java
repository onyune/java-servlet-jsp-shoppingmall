//package com.nhnacademy.shoppingmall.controller.admin;
//
//import com.nhnacademy.shoppingmall.categories.service.CategoryService;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.order.service.order_service.OrderService;
//import com.nhnacademy.shoppingmall.products.service.ProductService;
//import com.nhnacademy.shoppingmall.user.domain.User;
//import com.nhnacademy.shoppingmall.user.service.UserService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx(readOnly = true)
//@RequestMapping(method = Method.GET, value = "/admin/index.do")
//public class AdminPageController implements BaseController {
//    @Inject
//    private  UserService  userService;
//    @Inject
//    private  CategoryService categoryService;
//    @Inject
//    private  ProductService productService;
//    @Inject
//    private  OrderService orderService;
//
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        HttpSession session = req.getSession(false);
//        User user = (User) session.getAttribute("user");
//        req.setAttribute("totalUserCount", userService.getTotalCount());
//
//        req.setAttribute("totalProductCount", productService.getTotalCount());
//        req.setAttribute("totalCategoryCount", categoryService.getTotalCount());
//        req.setAttribute("totalOrderCount", orderService.getTotalCount());
//
//        req.setAttribute("adminUser", user);
//        return "admin/index";
//    }
//}
