package com.nhnacademy.shoppingmall.categories.service.impl;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.repository.CategoryRepository;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;

import java.util.List;

public class CategoryServiceImpl implements CategoryService {
    private  final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Category> getCategory() {
        return categoryRepository.findAll();
    }
}
