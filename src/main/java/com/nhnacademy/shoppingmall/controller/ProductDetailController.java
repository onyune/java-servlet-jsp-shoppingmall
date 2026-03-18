package com.nhnacademy.shoppingmall.controller;

import com.nhnacademy.shoppingmall.common.util.RecentProductCookieManager;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequiredArgsConstructor
public class ProductDetailController implements BaseController {
    private final ProductService productService;

    @GetMapping("/product/detail.do")
    public String productDetail(@RequestParam int productId, Model model, HttpServletRequest req, HttpServletResponse resp){
        Product product = productService.getProduct(productId);
        model.addAttribute("product", product);

        resp.addCookie(RecentProductCookieManager.addRecentProduct(req, productId));

        return "shop/products/product_detail";
    }
}
