package com.nhnacademy.shoppingmall.products.domain;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@EqualsAndHashCode(of="productId")
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class Product {
    private int productId;
    private String productName;
    private int productPrice;
    private int productStock;
    private String productImage;
    private List<Category> categories;

    public String getDisplayImage(){
        if(this.productImage == null || this.productImage.trim().isEmpty()){
            return "/resources/no-image.png";
        }
        return this.productImage;
    }
}

