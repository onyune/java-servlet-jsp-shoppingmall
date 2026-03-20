package com.nhnacademy.shoppingmall.categories.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.exception.CategoryAlreadyNameException;
import com.nhnacademy.shoppingmall.categories.exception.CategoryNotFoundException;
import com.nhnacademy.shoppingmall.categories.repository.CategoryRepository;
import com.nhnacademy.shoppingmall.common.page.Page;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CategoryServiceImplTest {

    @Mock
    CategoryRepository categoryRepository;

    @InjectMocks
    CategoryServiceImpl categoryService;

    static final int TEST_CATEGORY_ID = 1;
    static final String TEST_CATEGORY_NAME = "테스트카테고리";
    static final String TEST_CATEGORY_NAME_UPDATED = "수정카테고리";

    private Category buildCategory() {
        return new Category(TEST_CATEGORY_ID, TEST_CATEGORY_NAME);
    }

    @Test
    void getCategoriesList_success() {
        List<Category> mockList = List.of(buildCategory());
        when(categoryRepository.findAll()).thenReturn(mockList);

        List<Category> result = categoryService.getCategoriesList();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCategoryName()).isEqualTo(TEST_CATEGORY_NAME);
        verify(categoryRepository, times(1)).findAll();
    }

    @Test
    void getCategories_success() {
        List<Category> mockList = List.of(buildCategory());
        when(categoryRepository.findAllPage(0, 10)).thenReturn(mockList);
        when(categoryRepository.count()).thenReturn(1);

        Page<Category> result = categoryService.getCategories(1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(categoryRepository, times(1)).findAllPage(0, 10);
        verify(categoryRepository, times(1)).count();
    }

    @Test
    void save_success() {
        when(categoryRepository.save(any(Category.class))).thenReturn(1);

        assertThatCode(() -> categoryService.save(TEST_CATEGORY_NAME))
                .doesNotThrowAnyException();

        verify(categoryRepository, times(1)).save(any(Category.class));
    }

    @Test
    void save_nullCategoryName_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> categoryService.save(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("카테고리 이름이 null입니다.");

        verify(categoryRepository, never()).save(any());
    }

    @Test
    void createCategory_success() {
        Category category = buildCategory();
        when(categoryRepository.existsByName(TEST_CATEGORY_NAME)).thenReturn(false);
        when(categoryRepository.save(category)).thenReturn(1);

        assertThatCode(() -> categoryService.createCategory(category))
                .doesNotThrowAnyException();

        verify(categoryRepository, times(1)).existsByName(TEST_CATEGORY_NAME);
        verify(categoryRepository, times(1)).save(category);
    }

    @Test
    void createCategory_alreadyExists_throwsCategoryAlreadyNameException() {
        Category category = buildCategory();
        when(categoryRepository.existsByName(TEST_CATEGORY_NAME)).thenReturn(true);

        assertThatThrownBy(() -> categoryService.createCategory(category))
                .isInstanceOf(CategoryAlreadyNameException.class);

        verify(categoryRepository, never()).save(any());
    }

    @Test
    void getCategory_success() {
        when(categoryRepository.findById(TEST_CATEGORY_ID)).thenReturn(Optional.of(buildCategory()));

        Category result = categoryService.getCategory(TEST_CATEGORY_ID);

        assertThat(result).isNotNull();
        assertThat(result.getCategoryId()).isEqualTo(TEST_CATEGORY_ID);
        assertThat(result.getCategoryName()).isEqualTo(TEST_CATEGORY_NAME);
        verify(categoryRepository, times(1)).findById(TEST_CATEGORY_ID);
    }

    @Test
    void getCategory_notFound_throwsCategoryNotFoundException() {
        when(categoryRepository.findById(TEST_CATEGORY_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> categoryService.getCategory(TEST_CATEGORY_ID))
                .isInstanceOf(CategoryNotFoundException.class);

        verify(categoryRepository, times(1)).findById(TEST_CATEGORY_ID);
    }

    @Test
    void modifyCategory_success() {
        Category category = new Category(TEST_CATEGORY_ID, TEST_CATEGORY_NAME_UPDATED);
        when(categoryRepository.existsByName(TEST_CATEGORY_NAME_UPDATED)).thenReturn(false);
        when(categoryRepository.update(category)).thenReturn(1);

        assertThatCode(() -> categoryService.modifyCategory(category))
                .doesNotThrowAnyException();

        verify(categoryRepository, times(1)).existsByName(TEST_CATEGORY_NAME_UPDATED);
        verify(categoryRepository, times(1)).update(category);
    }

    @Test
    void modifyCategory_alreadyExists_throwsCategoryAlreadyNameException() {
        Category category = new Category(TEST_CATEGORY_ID, TEST_CATEGORY_NAME_UPDATED);
        when(categoryRepository.existsByName(TEST_CATEGORY_NAME_UPDATED)).thenReturn(true);

        assertThatThrownBy(() -> categoryService.modifyCategory(category))
                .isInstanceOf(CategoryAlreadyNameException.class);

        verify(categoryRepository, never()).update(any());
    }

    @Test
    void removeCategory_success() {
        when(categoryRepository.countById(TEST_CATEGORY_ID)).thenReturn(1);
        when(categoryRepository.deleteById(TEST_CATEGORY_ID)).thenReturn(1);

        assertThatCode(() -> categoryService.removeCategory(TEST_CATEGORY_ID))
                .doesNotThrowAnyException();

        verify(categoryRepository, times(1)).deleteById(TEST_CATEGORY_ID);
    }

    @Test
    void removeCategory_notFound_throwsCategoryNotFoundException() {
        when(categoryRepository.countById(TEST_CATEGORY_ID)).thenReturn(0);

        assertThatThrownBy(() -> categoryService.removeCategory(TEST_CATEGORY_ID))
                .isInstanceOf(CategoryNotFoundException.class);

        verify(categoryRepository, never()).deleteById(anyInt());
    }

    @Test
    void getTotalCount_success() {
        when(categoryRepository.count()).thenReturn(5);

        int result = categoryService.getTotalCount();

        assertThat(result).isEqualTo(5);
        verify(categoryRepository, times(1)).count();
    }
}