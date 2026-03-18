package com.nhnacademy.shoppingmall.controller.admin;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.exception.CategoryAlreadyNameException;
import com.nhnacademy.shoppingmall.categories.exception.CategoryNotFoundException;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Slf4j
@Controller
@RequestMapping("/admin/category")
public class AdminCategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list.do")
    public String getCategoryList(Model model, HttpServletRequest req){
        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;
        Page<Category> categories = categoryService.getCategories(page,pageSize);

        model.addAttribute("categories", categories);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);
        return "admin/category/list";
    }

    @GetMapping("/modify.do")
    public String updateFormCategory(Model model, HttpServletRequest req){
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));

        try {
            Category category = categoryService.getCategory(categoryId);
            model.addAttribute("category", category);
        } catch (Exception e) {
            log.error("카테고리 수정 폼 조회 실패: {}", e.getMessage());
            return "redirect:/admin/index.do";
        }
        return "admin/category/modify_form";
    }

    @GetMapping("/register.do")
    public String registerFormCategory(){
        return "admin/category/register";
    }


    @PostMapping("/modify.do")
    public String updateCategory(Model model, HttpServletRequest req){
        int categoryId = Integer.parseInt(req.getParameter("categoryId"));
        String categoryName = req.getParameter("categoryName");
        try{
            categoryService.modifyCategory(new Category(categoryId, categoryName));
            return "redirect:/admin/category/list.do";
        }catch (CategoryAlreadyNameException e) {
            model.addAttribute("errorMessage", e.getMessage());

            model.addAttribute("categoryName", categoryName);

            return "admin/category/modify_form";
        }
    }

    @PostMapping("/register.do")
    public String registerCategory(Model model, HttpServletRequest req){
        String categoryName = req.getParameter("categoryName");

        try {
            Category category = new Category(0,categoryName);
            categoryService.createCategory(category);

            return "redirect:/admin/category/list.do";

        } catch (CategoryAlreadyNameException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("categoryName", categoryName);
            return "admin/category/register";
        }
    }
    @PostMapping("/delete.do")
    public String deleteCategory(Model model, HttpServletRequest req){
        int categoryId= Integer.parseInt(req.getParameter("categoryId"));

        try{
            categoryService.removeCategory(categoryId);
        }catch (CategoryNotFoundException e){
            log.error("카테고리 삭제 중 실패 -> 카테고리 아이디를 찾을 수 없습니다. ID:{}", categoryId);
            return "redirect:/admin/category/list.do?errorMessage=" + e.getMessage();
        }
        return "redirect:/admin/category/list.do";
    }


}




