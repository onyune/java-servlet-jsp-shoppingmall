package com.nhnacademy.shoppingmall.controller.admin.category;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.categories.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping.Method;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RequestMapping(method = Method.GET, value = "/admin/category/list.do")
public class AdminCategoryListController implements BaseController {
    private final CategoryService categoryService = new CategoryServiceImpl(new CategoryRepositoryImpl());


    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;
        Page<Category> categories = categoryService.getCategories(page,pageSize);


        req.setAttribute("categories", categories);
        req.setAttribute("currentPage", page);
        req.setAttribute("pageSize", pageSize);
        return "admin/category/list";
    }
}
