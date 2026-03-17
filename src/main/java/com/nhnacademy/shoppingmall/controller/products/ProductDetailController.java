package com.nhnacademy.shoppingmall.controller.products;

import com.nhnacademy.shoppingmall.common.mvc.annotation.Inject;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.annotation.Tx;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.common.util.RecentProductCookieManager;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Tx(readOnly = true)
@RequestMapping(method = RequestMapping.Method.GET, value = "/product/detail.do")
public class ProductDetailController implements BaseController {
    @Inject
    private ProductService productService;


    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        int productId = Integer.parseInt(req.getParameter("productId"));

        Product product = productService.getProduct(productId);
        req.setAttribute("product", product);

        resp.addCookie(RecentProductCookieManager.addRecentProduct(req, productId));

        return "shop/products/product_detail";
    }
}
