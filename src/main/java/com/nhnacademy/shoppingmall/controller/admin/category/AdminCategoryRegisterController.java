//package com.nhnacademy.shoppingmall.controller.admin.category;
//
//import com.nhnacademy.shoppingmall.categories.domain.Category;
//import com.nhnacademy.shoppingmall.categories.exception.CategoryAlreadyNameException;
//import com.nhnacademy.shoppingmall.categories.service.CategoryService;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@Tx
//@RequestMapping(method = Method.POST, value = "/admin/category/register.do")
//public class AdminCategoryRegisterController implements BaseController {
//    @Inject
//    private CategoryService categoryService;
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        String categoryName = req.getParameter("categoryName");
//
//        try {
//            Category category = new Category(0,categoryName);
//            categoryService.createCategory(category);
//
//            return "redirect:/admin/category/list.do";
//
//        } catch (CategoryAlreadyNameException e) {
//            req.setAttribute("errorMessage", e.getMessage());
//            req.setAttribute("categoryName", categoryName);
//            return "admin/category/register";
//        }
//    }
//}
