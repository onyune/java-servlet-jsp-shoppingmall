package com.nhnacademy.shoppingmall.cart.controller;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
import com.nhnacademy.shoppingmall.common.mvc.controller.BaseController;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.impl.ProductRepositoryImpl;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import com.nhnacademy.shoppingmall.products.service.impl.ProductServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;
import java.util.List;

@RequestMapping(method = RequestMapping.Method.POST, value = "/cart/add.do")
public class CartAddController implements BaseController {
    private final ProductService productService;

    public CartAddController() {
        this.productService = new ProductServiceImpl(new ProductRepositoryImpl());
    }

    @Override
    public String execute(HttpServletRequest req, HttpServletResponse resp) {
        int productId = Integer.parseInt(req.getParameter("productId"));
        int quantity = Integer.parseInt(req.getParameter("quantity"));

        HttpSession session = req.getSession();

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if(cart == null){
            cart = new ArrayList<>();
        }

        for(CartItem cartItem : cart){
            if(cartItem.getProductId() == productId){
                return "redirect:/product/detail.do?productId=" + productId + "&error=duplicate_cart";
            }
        }
        Product product = productService.getProduct(productId);

        CartItem newItem = new CartItem(
                product.getProductId(),
                product.getProductName(),
                product.getProductPrice(),
                product.getProductImage(),
                quantity
        );
        cart.add(newItem);
        session.setAttribute("cart", cart);

        return "redirect:/cart/list.do";
    }
}
