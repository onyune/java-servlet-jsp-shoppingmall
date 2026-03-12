package com.nhnacademy.shoppingmall.products.controller;

import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RequestMapping(method = RequestMapping.Method.POST, value = "/admin/product/delete.do")
public class AdminProductDeleteController implements BaseController {
    private final ProductService productService;

    public AdminProductDeleteController() {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        try{
            int productId = Integer.parseInt(req.getParameter("productId"));

            productService.deleteProduct(productId);

            return "redirect:/admin/product/list.do";
        }catch (Exception e){
            return "redirect:/admin/product/list.do?error=delete_failed";
        }
    }
}
