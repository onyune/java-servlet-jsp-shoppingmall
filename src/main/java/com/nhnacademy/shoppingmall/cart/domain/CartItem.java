package com.nhnacademy.shoppingmall.cart.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {
    private int productId;
    private String productName;
    private int productPrice;
    private String productImage;
    private int quantity;
}
