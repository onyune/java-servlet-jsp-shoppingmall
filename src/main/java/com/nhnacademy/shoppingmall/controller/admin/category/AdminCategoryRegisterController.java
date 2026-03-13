package com.nhnacademy.shoppingmall.controller.admin.category;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.exception.CategoryAlreadyNameException;
import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.categories.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RequestMapping(method = Method.POST, value = "/admin/category/register.do")
public class AdminCategoryRegisterController implements BaseController {
    private final CategoryService categoryService = new CategoryServiceImpl(new CategoryRepositoryImpl());
    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        String categoryName = req.getParameter("categoryName");

        try {
            Category category = new Category(0,categoryName);
            categoryService.createCategory(category);

            return "redirect:/admin/category/list.do";

        } catch (CategoryAlreadyNameException e) {
            req.setAttribute("errorMessage", e.getMessage());

            req.setAttribute("categoryName", categoryName);

            return "admin/category/register";
        }
    }
}
