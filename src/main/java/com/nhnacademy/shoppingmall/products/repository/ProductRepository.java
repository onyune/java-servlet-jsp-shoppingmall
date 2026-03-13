package com.nhnacademy.shoppingmall.products.repository;

import com.nhnacademy.shoppingmall.products.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findAll(int offset, int pageSize);
    List<Product> findByKeyword(String keyword, int offset, int pageSize);
    List<Product> findByCategoryId(int categoryId, int offset, int pageSize);
    int save(Product product);
    Optional<Product> findById(int productId);
    int update(Product product);
    int deleteByProductId(int productId);
    int count();

    int updateStock(int productId, int quantityChange);
    int countByKeyword(String keyword);
    int countByCategoryId(int categoryId);
}
