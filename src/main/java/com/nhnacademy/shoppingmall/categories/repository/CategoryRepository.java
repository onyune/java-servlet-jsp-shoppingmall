package com.nhnacademy.shoppingmall.categories.repository;

import com.nhnacademy.shoppingmall.categories.domain.Category;

import java.util.List;

public interface CategoryRepository {
    List<Category> findAll();
}
