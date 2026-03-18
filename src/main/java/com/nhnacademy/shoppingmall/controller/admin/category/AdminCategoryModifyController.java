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
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@Tx
//@RequestMapping(method = Method.POST, value = "/admin/category/modify.do")
//public class AdminCategoryModifyController implements BaseController {
//    @Inject
//    private CategoryService categoryService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
//        String categoryName = req.getParameter("categoryName");
//
//        try{
//            categoryService.modifyCategory(new Category(categoryId, categoryName));
//            return "redirect:/admin/category/list.do";
//        }catch (CategoryAlreadyNameException e) {
//            req.setAttribute("errorMessage", e.getMessage());
//
//            req.setAttribute("categoryName", categoryName);
//
//            return "admin/category/modify_form";
//        }
//
//    }
//}
