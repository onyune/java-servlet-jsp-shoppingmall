package com.nhnacademy.shoppingmall.categories.service.impl;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.exception.CategoryAlreadyNameException;
import com.nhnacademy.shoppingmall.categories.exception.CategoryNotFoundException;
import com.nhnacademy.shoppingmall.categories.repository.CategoryRepository;
import com.nhnacademy.shoppingmall.categories.service.CategoryService;
import com.nhnacademy.shoppingmall.common.page.Page;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Category> getCategoriesList() {
        return categoryRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Category> getCategories(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Category> categories = categoryRepository.findAllPage(offset, pageSize);
        int totalCount = categoryRepository.count();
        return new Page<>(categories, totalCount);
    }

    @Override
    public void save(String categoryName) {
        if (categoryName == null) {
            throw new IllegalArgumentException("카테고리 이름이 null입니다.");
        }

        categoryRepository.save(new Category(0, categoryName));
    }

    @Override
    public void createCategory(Category category) {
        if (categoryRepository.existsByName(category.getCategoryName())) {
            throw new CategoryAlreadyNameException("이미 존재하는 카테고리 이름입니다.");
        }
        categoryRepository.save(category);
    }

    @Transactional(readOnly = true)
    @Override
    public Category getCategory(int categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(()-> new CategoryNotFoundException(categoryId));
    }

    @Override
    public void modifyCategory(Category category) {
        if (categoryRepository.existsByName(category.getCategoryName())) {
            throw new CategoryAlreadyNameException("이미 존재하는 카테고리 이름입니다.");
        }
        categoryRepository.update(category);
    }

    @Override
    public void removeCategory(int categoryId) {
        if(categoryRepository.countById(categoryId)==0){
            throw new CategoryNotFoundException(categoryId);
        }

        categoryRepository.deleteById(categoryId);
    }

    @Transactional(readOnly = true)
    @Override
    public int getTotalCount() {
        return categoryRepository.count();
    }
}
