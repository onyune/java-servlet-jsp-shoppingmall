package com.nhnacademy.shoppingmall.products.repository;

import com.nhnacademy.shoppingmall.products.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findAll(int page, int pageSize);
    int save(Product product);
    Optional<Product> findById(int productId);
    int update(Product product);
    int deleteByProductId(int productId);
    int count();

    int updateStock(int productId, int quantityChange);
}
