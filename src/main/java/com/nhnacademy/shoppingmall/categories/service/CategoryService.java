package com.nhnacademy.shoppingmall.categories.service;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.common.page.Page;
import java.util.List;

public interface CategoryService {
    List<Category> getCategoriesList();
    Page<Category> getCategories(int page, int pageSize);
    void save(String categoryName);
    void createCategory(Category category);
    Category getCategory(int categoryId);
    void modifyCategory(Category category);
    void removeCategory(int categoryId);
    int getTotalCount();
}
