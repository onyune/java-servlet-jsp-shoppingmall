package com.nhnacademy.shoppingmall.categories.repository.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class CategoryRepositoryImplTest {

    static final String TEST_CATEGORY_NAME = "테스트카테고리_unique_xyz";
    static final String TEST_CATEGORY_NAME_UPDATED = "수정카테고리_unique_xyz";

    CategoryRepositoryImpl categoryRepository;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        categoryRepository = new CategoryRepositoryImpl();
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private int saveTestCategory() {
        categoryRepository.save(new Category(0, TEST_CATEGORY_NAME));
        return categoryRepository.findAll()
                .stream()
                .filter(c -> c.getCategoryName().equals(TEST_CATEGORY_NAME))
                .findFirst()
                .orElseThrow()
                .getCategoryId();
    }

    @Test
    @Order(1)
    void save() {
        Category category = new Category(0, TEST_CATEGORY_NAME);

        int result = categoryRepository.save(category);

        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(2)
    void findAll_containsSavedCategory() {
        categoryRepository.save(new Category(0, TEST_CATEGORY_NAME));

        List<Category> result = categoryRepository.findAll();

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).anyMatch(c -> c.getCategoryName().equals(TEST_CATEGORY_NAME));
    }

    @Test
    @Order(3)
    void findAllPage_success() {
        categoryRepository.save(new Category(0, TEST_CATEGORY_NAME));

        List<Category> result = categoryRepository.findAllPage(0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
    }

    @Test
    @Order(4)
    void findAllPage_offsetBeyondTotal_returnsEmpty() {
        List<Category> result = categoryRepository.findAllPage(99999, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @Order(5)
    void findById_success() {
        int categoryId = saveTestCategory();

        Optional<Category> result = categoryRepository.findById(categoryId);

        assertThat(result).isPresent();
        assertThat(result.get().getCategoryId()).isEqualTo(categoryId);
        assertThat(result.get().getCategoryName()).isEqualTo(TEST_CATEGORY_NAME);
    }

    @Test
    @Order(6)
    void findById_notFound_returnsEmpty() {
        Optional<Category> result = categoryRepository.findById(-999);

        assertThat(result).isEmpty();
    }

    @Test
    @Order(7)
    void update_success() {
        int categoryId = saveTestCategory();
        Category updateCategory = new Category(categoryId, TEST_CATEGORY_NAME_UPDATED);

        int result = categoryRepository.update(updateCategory);

        assertThat(result).isEqualTo(1);
        Optional<Category> found = categoryRepository.findById(categoryId);
        assertThat(found).isPresent();
        assertThat(found.get().getCategoryName()).isEqualTo(TEST_CATEGORY_NAME_UPDATED);
    }

    @Test
    @Order(8)
    void deleteById_success() {
        int categoryId = saveTestCategory();

        int result = categoryRepository.deleteById(categoryId);

        assertThat(result).isEqualTo(1);
        assertThat(categoryRepository.findById(categoryId)).isEmpty();
    }

    @Test
    @Order(9)
    void countById_exists_returnsOne() {
        int categoryId = saveTestCategory();

        int count = categoryRepository.countById(categoryId);

        assertThat(count).isEqualTo(1);
    }

    @Test
    @Order(10)
    void countById_notExists_returnsZero() {
        int count = categoryRepository.countById(-999);

        assertThat(count).isEqualTo(0);
    }

    @Test
    @Order(11)
    void count_increasesAfterSave() {
        int before = categoryRepository.count();
        categoryRepository.save(new Category(0, TEST_CATEGORY_NAME));

        int after = categoryRepository.count();

        assertThat(after).isEqualTo(before + 1);
    }

    @Test
    @Order(12)
    void existsByName_exists_returnsTrue() {
        categoryRepository.save(new Category(0, TEST_CATEGORY_NAME));

        boolean result = categoryRepository.existsByName(TEST_CATEGORY_NAME);

        assertThat(result).isTrue();
    }

    @Test
    @Order(13)
    void existsByName_notExists_returnsFalse() {
        boolean result = categoryRepository.existsByName("존재하지않는카테고리_xyz_99999");

        assertThat(result).isFalse();
    }
}