package com.nhnacademy.shoppingmall.products.service;

import com.nhnacademy.shoppingmall.products.domain.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    void createProduct(Product product);

    Product getProduct(int productId);

    void updateProduct(Product product);

    void deleteProduct(int productId);
}
