package com.nhnacademy.shoppingmall.controller.index;

import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.categories.service.impl.CategoryServiceImpl;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.common.util.RecentProductCookieManager;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Objects;

@RequestMapping(method = RequestMapping.Method.GET,value = {"/index.do"})
public class IndexController implements BaseController {
    private final ProductService productService;
    private final CategoryService categoryService;

    public IndexController() {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
        this.categoryService = new CategoryServiceImpl(new CategoryRepositoryImpl());

    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {

        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;

        String keyword = req.getParameter("keyword");
        String categoryParam = req.getParameter("categoryId");
        Integer categoryId = null;
        if (keyword == null || keyword.isBlank()) {
            categoryId = (categoryParam != null && !categoryParam.isBlank())
                    ? Integer.parseInt(categoryParam)
                    : null;
        }

        Page<Product> productPage;
        if (keyword != null && !keyword.isBlank()) {
            productPage = productService.getProductsByKeyword(keyword, page, pageSize);
        } else if (categoryId != null) {
            productPage = productService.getProductsByCategory(categoryId, page, pageSize);
        } else {
            productPage = productService.getAllProducts(page, pageSize);
        }

        req.setAttribute("productList", productPage.getContent());
        req.setAttribute("currentPage", page);
        req.setAttribute("pageSize", pageSize);
        req.setAttribute("totalPages", (productPage.getTotalCount() + pageSize - 1) / pageSize);
        req.setAttribute("keyword", keyword);
        req.setAttribute("selectedCategoryId", categoryId);
        req.setAttribute("categoryList", categoryService.getCategoriesList());

        List<Integer> recentIds = RecentProductCookieManager.getRecentProductIds(req);
        if (!recentIds.isEmpty()) {
            List<Product> recentProducts = recentIds.stream()
                    .map(productService::findProduct)
                    .filter(Objects::nonNull)
                    .toList();
            req.setAttribute("recentProducts", recentProducts);
        }
        return "shop/main/index";
    }
}