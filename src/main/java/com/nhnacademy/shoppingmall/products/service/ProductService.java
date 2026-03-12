package com.nhnacademy.shoppingmall.products.service;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.products.domain.Product;

public interface ProductService {
    Page<Product> getAllProducts(int page, int pageSize);
    void createProduct(Product product);

    Product getProduct(int productId);
    Product findProduct(int productId);

    void updateProduct(Product product);

    void deleteProduct(int productId);
}
