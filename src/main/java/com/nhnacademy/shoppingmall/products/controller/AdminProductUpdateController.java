package com.nhnacademy.shoppingmall.products.controller;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.categories.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RequestMapping(method = RequestMapping.Method.GET, value = "/admin/product/update.do")
public class AdminProductUpdateController implements BaseController {
    private final ProductService productService;
    private final CategoryService categoryService;

    public AdminProductUpdateController() {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
        this.categoryService = new CategoryServiceImpl(new CategoryRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        String productIdParam = req.getParameter("productId");

        if (productIdParam == null || productIdParam.isBlank()) {
            log.warn("productIdParam is null or blank");
            return "redirect:/admin/product/list.do";
        }
        int productId = Integer.parseInt(productIdParam) ;
        List<Category> categories = categoryService.getCategoriesList();
        req.setAttribute("categories", categories);

        Product product = productService.getProduct(productId);
        req.setAttribute("product", product);

        return "shop/products/product_form";
    }
}
