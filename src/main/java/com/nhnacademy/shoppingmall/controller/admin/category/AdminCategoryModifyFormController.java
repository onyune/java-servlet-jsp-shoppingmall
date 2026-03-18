//package com.nhnacademy.shoppingmall.controller.admin.category;
//
//import com.nhnacademy.shoppingmall.categories.domain.Category;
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
//@Tx(readOnly = true)
//@RequestMapping(method = Method.GET, value = "/admin/category/modify.do")
//public class AdminCategoryModifyFormController implements BaseController {
//    @Inject
//    private CategoryService categoryService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
//
//        try {
//            Category category = categoryService.getCategory(categoryId);
//            req.setAttribute("category", category);
//        } catch (Exception e) {
//            log.error("카테고리 수정 폼 조회 실패: {}", e.getMessage());
//            return "redirect:/admin/index.do";
//        }
//        return "admin/category/modify_form";
//    }
//}
