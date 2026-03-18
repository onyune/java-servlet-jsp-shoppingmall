//package com.nhnacademy.shoppingmall.controller.cart;
//
//import com.nhnacademy.shoppingmall.cart.domain.CartItem;
//import com.nhnacademy.shoppingmall.common.mvc.annotation.RequestMapping;
//import com.nhnacademy.shoppingmall.controller.BaseController;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//import java.util.List;
//
//@RequestMapping(method = RequestMapping.Method.POST, value = "/cart/delete.do")
//public class CartDeleteController implements BaseController {
//    @Override
//    public String execute(HttpServletRequest req, HttpServletResponse resp) {
//        int productId = Integer.parseInt(req.getParameter("productId"));
//
//        HttpSession session = req.getSession();
//        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
//
//        if(cart != null){
//            cart.removeIf(cartItem -> cartItem.getProductId() == productId);
//            session.setAttribute("cart", cart);
//        }
//        return "redirect:/cart/list.do";
//    }
//}
