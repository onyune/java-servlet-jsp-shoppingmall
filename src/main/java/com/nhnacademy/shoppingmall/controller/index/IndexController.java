package com.nhnacademy.shoppingmall.controller.index;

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

    public IndexController() {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());

    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {

        String pageParam = req.getParameter("page");
        int page = (pageParam != null && !pageParam.isBlank()) ? Integer.parseInt(pageParam) : 1;
        int pageSize = 10;
        Page<Product> productList = productService.getAllProducts(page, pageSize);

        req.setAttribute("productList", productList.getContent());
        req.setAttribute("currentPage", page);
        req.setAttribute("pageSize", pageSize);
        req.setAttribute("totalPages", (productList.getTotalCount() + pageSize - 1) / pageSize);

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