//package com.nhnacademy.shoppingmall.controller.products;
//
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.products.service.ProductService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//@Tx
//@RequestMapping(method = RequestMapping.Method.POST, value = "/admin/product/delete.do")
//public class AdminProductDeleteController implements BaseController {
//    @Inject
//    private ProductService productService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        try{
//            int productId = Integer.parseInt(req.getParameter("productId"));
//
//            productService.deleteProduct(productId);
//
//            return "redirect:/admin/product/list.do";
//        }catch (Exception e){
//            return "redirect:/admin/product/list.do?error=delete_failed";
//        }
//    }
//}
