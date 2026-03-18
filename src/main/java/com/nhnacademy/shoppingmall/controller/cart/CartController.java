package com.nhnacademy.shoppingmall.controller.cart;

import com.nhnacademy.shoppingmall.cart.domain.CartItem;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@Slf4j
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private ProductService productService;

    @GetMapping("/list.do")
    public String cartList(){
        return "/shop/cart/cart_list";
    }

    @PostMapping("/add.do")
    public String cartAdd( HttpSession session,
                          @RequestParam("productId")int productId,
                          @RequestParam("quantity") int quantity
    ){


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

    @PostMapping("/delete.do")
    public String cartDelete(HttpSession session, @RequestParam("productId") int productId){

        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if(cart != null){
            cart.removeIf(cartItem -> cartItem.getProductId() == productId);
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart/list.do";
    }

    @PostMapping("/update.do")
    public String cartUpdate( HttpSession session,
                             @RequestParam("productId") int productId,
                             @RequestParam("quantity") int quantity
    ){
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if(cart != null){
            for(CartItem cartItem : cart){
                if(cartItem.getProductId() == productId){
                    cartItem.setQuantity(quantity);
                    break;
                }
            }
            session.setAttribute("cart", cart);
        }
        return "redirect:/cart/list.do";
    }
}















