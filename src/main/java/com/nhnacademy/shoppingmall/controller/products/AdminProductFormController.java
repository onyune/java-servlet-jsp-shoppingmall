//package com.nhnacademy.shoppingmall.controller.products;
//
//import com.nhnacademy.shoppingmall.categories.domain.Category;
//import com.nhnacademy.shoppingmall.categories.service.CategoryService;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import java.util.List;
//
//@Tx(readOnly = true)
//@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/product/register.do")
//public class AdminProductFormController implements BaseController {
//    @Inject
//    private CategoryService categoryService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        List<Category> categories = categoryService.getCategoriesList();
//        req.setAttribute("categories", categories);
//
//        return "shop/products/product_form";
//    }
//}
