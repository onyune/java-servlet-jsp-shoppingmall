//package com.nhnacademy.shoppingmall.controller.products;
//
//import com.nhnacademy.shoppingmall.categories.domain.Category;
//import com.nhnacademy.shoppingmall.categories.service.CategoryService;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import com.nhnacademy.shoppingmall.products.domain.Product;
//import com.nhnacademy.shoppingmall.products.service.ProductService;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.util.List;
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx(readOnly = true)
//@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/product/update.do")
//public class AdminProductUpdateController implements BaseController {
//    @Inject
//    private  ProductService productService;
//    @Inject
//    private  CategoryService categoryService;
//
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String productIdParam = req.getParameter("productId");
//
//        if (productIdParam == null || productIdParam.isBlank()) {
//            log.warn("productIdParam is null or blank");
//            return "redirect:/admin/product/list.do";
//        }
//        int productId = Integer.parseInt(productIdParam) ;
//        List<Category> categories = categoryService.getCategoriesList();
//        req.setAttribute("categories", categories);
//
//        Product product = productService.getProduct(productId);
//        req.setAttribute("product", product);
//
//        return "shop/products/product_form";
//    }
//}
