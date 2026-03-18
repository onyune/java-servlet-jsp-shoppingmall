package com.nhnacademy.shoppingmall.controller.index;

import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.common.util.RecentProductCookieManager;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Objects;

//@Tx(readOnly = true)
@Controller
public class IndexController{
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/index.do")
    public String Index(
            Model model,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "categoryId", required = false) Integer categoryId,
            HttpServletRequest req
    ){
        int pageSize = 10;

        if (keyword != null || !keyword.isBlank()) {
            categoryId = null;
        }

        Page<Product> productPage;
        if (keyword != null && !keyword.isBlank()) {
            productPage = productService.getProductsByKeyword(keyword, page, pageSize);
        } else if (categoryId != null) {
            productPage = productService.getProductsByCategory(categoryId, page, pageSize);
        } else {
            productPage = productService.getAllProducts(page, pageSize);
        }

        model.addAttribute("productList", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPages", (productPage.getTotalCount() + pageSize - 1) / pageSize);
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("categoryList", categoryService.getCategoriesList());

        List<Integer> recentIds = RecentProductCookieManager.getRecentProductIds(req);
        if (!recentIds.isEmpty()) {
            List<Product> recentProducts = recentIds.stream()
                    .map(productService::findProduct)
                    .filter(Objects::nonNull)
                    .toList();
            model.addAttribute("recentProducts", recentProducts);
        }
        return "shop/main/index";
    }
}