//package com.nhnacademy.shoppingmall.controller.admin.category;
//
//import com.nhnacademy.shoppingmall.categories.exception.CategoryNotFoundException;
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
//@RequestMapping(method = Method.POST, value = "/admin/category/delete.do")
//public class AdminCategoryDeleteController implements BaseController {
//    @Inject
//    private CategoryService categoryService;
//
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        int categoryId= Integer.parseInt(req.getParameter("categoryId"));
//
//        try{
//            categoryService.removeCategory(categoryId);
//        }catch (CategoryNotFoundException e){
//            log.error("카테고리 삭제 중 실패 -> 카테고리 아이디를 찾을 수 없습니다. ID:{}", categoryId);
//            return "redirect:/admin/category/list.do?errorMessage=" + e.getMessage();
//        }
//        return "redirect:/admin/category/list.do";
//    }
//}
