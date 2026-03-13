package com.nhnacademy.shoppingmall.categories.repository;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    List<Category> findAll();
    List<Category> findAllPage(int offset, int pageSize);
    Optional<Category> findById (int categoryId);
    int save(Category category);
    int update(Category category);
    int deleteById(int categoryId);
    int countById(int categoryId);
    int count();
    boolean existsByName(String categoryName);
}
