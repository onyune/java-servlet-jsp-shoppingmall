package com.nhnacademy.shoppingmall.products.domain;

import lombok.*;

@Getter
@EqualsAndHashCode(of="productId")
@ToString
@AllArgsConstructor
@Setter
public class Product {
    private int productId;
    private String productName;
    private int productPrice;
    private int productStock;
    private String productImage;
    private int categoryId;

    public String getDisplayImage(){
        if(this.productImage == null || this.productImage.trim().isEmpty()){
            return "/resources/no-image.png";
        }
        return this.productImage;
    }
}

