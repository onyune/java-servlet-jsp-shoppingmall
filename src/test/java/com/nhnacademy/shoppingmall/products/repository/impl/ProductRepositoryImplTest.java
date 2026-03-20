package com.nhnacademy.shoppingmall.products.repository.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.repository.impl.CategoryRepositoryImpl;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.products.domain.Product;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProductRepositoryImplTest {

    static final String TEST_PRODUCT_NAME = "테스트상품_unique_xyz";
    static final int TEST_PRODUCT_PRICE = 5000;
    static final int TEST_PRODUCT_STOCK = 100;
    static final String TEST_PRODUCT_IMAGE = "test.jpg";

    ProductRepositoryImpl productRepository;
    CategoryRepositoryImpl categoryRepository;

    int testCategoryId;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        productRepository = new ProductRepositoryImpl();
        categoryRepository = new CategoryRepositoryImpl();

        // products_category 테이블 FK(category_id) 를 위해 카테고리 먼저 insert
        categoryRepository.save(new Category(0, "테스트카테고리_prod_xyz"));
        testCategoryId = categoryRepository.findAll()
                .stream()
                .filter(c -> c.getCategoryName().equals("테스트카테고리_prod_xyz"))
                .findFirst()
                .orElseThrow()
                .getCategoryId();
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private Product buildProduct() {
        return new Product(0, TEST_PRODUCT_NAME, TEST_PRODUCT_PRICE, TEST_PRODUCT_STOCK, TEST_PRODUCT_IMAGE, new ArrayList<>());
    }

    private Product buildProductWithCategory() {
        List<Category> categories = List.of(new Category(testCategoryId, "테스트카테고리_prod_xyz"));
        return new Product(0, TEST_PRODUCT_NAME, TEST_PRODUCT_PRICE, TEST_PRODUCT_STOCK, TEST_PRODUCT_IMAGE, new ArrayList<>(categories));
    }

    private int saveTestProduct() {
        productRepository.save(buildProduct());
        return productRepository.findAll(0, 1)
                .stream()
                .filter(p -> p.getProductName().equals(TEST_PRODUCT_NAME))
                .findFirst()
                .orElseThrow()
                .getProductId();
    }

    private int saveTestProductWithCategory() {
        productRepository.save(buildProductWithCategory());
        return productRepository.findAll(0, 100)
                .stream()
                .filter(p -> p.getProductName().equals(TEST_PRODUCT_NAME))
                .findFirst()
                .orElseThrow()
                .getProductId();
    }

    @Test
    @Order(1)
    void save_withoutCategory_success() {
        int result = productRepository.save(buildProduct());

        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(2)
    void save_withCategory_success() {
        int result = productRepository.save(buildProductWithCategory());

        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(3)
    void findById_success() {
        int productId = saveTestProduct();

        Optional<Product> result = productRepository.findById(productId);

        assertThat(result).isPresent();
        assertThat(result.get().getProductId()).isEqualTo(productId);
        assertThat(result.get().getProductName()).isEqualTo(TEST_PRODUCT_NAME);
        assertThat(result.get().getProductPrice()).isEqualTo(TEST_PRODUCT_PRICE);
        assertThat(result.get().getProductStock()).isEqualTo(TEST_PRODUCT_STOCK);
    }

    @Test
    @Order(4)
    void findById_withCategory_success() {
        int productId = saveTestProductWithCategory();

        Optional<Product> result = productRepository.findById(productId);

        assertThat(result).isPresent();
        assertThat(result.get().getCategories()).isNotEmpty();
        assertThat(result.get().getCategories().get(0).getCategoryId()).isEqualTo(testCategoryId);
    }

    @Test
    @Order(5)
    void findById_notFound_returnsEmpty() {
        Optional<Product> result = productRepository.findById(-999);

        assertThat(result).isEmpty();
    }

    @Test
    @Order(6)
    void findAll_success() {
        productRepository.save(buildProduct());

        List<Product> result = productRepository.findAll(0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).anyMatch(p -> p.getProductName().equals(TEST_PRODUCT_NAME));
    }

    @Test
    @Order(7)
    void findAll_paging_success() {
        productRepository.save(buildProduct());
        productRepository.save(new Product(0, "테스트상품2_xyz", 3000, 50, "test2.jpg", new ArrayList<>()));

        List<Product> firstPage = productRepository.findAll(0, 1);
        List<Product> secondPage = productRepository.findAll(1, 1);

        assertThat(firstPage).hasSize(1);
        assertThat(secondPage).hasSize(1);
        assertThat(firstPage.get(0).getProductId()).isNotEqualTo(secondPage.get(0).getProductId());
    }

    @Test
    @Order(8)
    void findByKeyword_success() {
        productRepository.save(buildProduct());

        List<Product> result = productRepository.findByKeyword("테스트상품_unique", 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).allMatch(p -> p.getProductName().contains("테스트상품_unique"));
    }

    @Test
    @Order(9)
    void findByKeyword_noMatch_returnsEmptyList() {
        List<Product> result = productRepository.findByKeyword("존재하지않는상품명_xyz_99999", 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @Order(10)
    void findByCategoryId_success() {
        productRepository.save(buildProductWithCategory());

        List<Product> result = productRepository.findByCategoryId(testCategoryId, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).anyMatch(p -> p.getProductName().equals(TEST_PRODUCT_NAME));
    }

    @Test
    @Order(11)
    void findByCategoryId_notExistCategory_returnsEmptyList() {
        List<Product> result = productRepository.findByCategoryId(-999, 0, 10);

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @Order(12)
    void update_success() {
        int productId = saveTestProduct();
        Product updated = new Product(productId, "수정된상품명_xyz", 9000, 200, "updated.jpg", new ArrayList<>());

        int result = productRepository.update(updated);

        assertThat(result).isEqualTo(1);
        Optional<Product> found = productRepository.findById(productId);
        assertThat(found).isPresent();
        assertThat(found.get().getProductName()).isEqualTo("수정된상품명_xyz");
        assertThat(found.get().getProductPrice()).isEqualTo(9000);
        assertThat(found.get().getProductStock()).isEqualTo(200);
    }

    @Test
    @Order(13)
    void update_withCategory_success() {
        int productId = saveTestProduct();
        List<Category> categories = List.of(new Category(testCategoryId, "테스트카테고리_prod_xyz"));
        Product updated = new Product(productId, "수정된상품명_xyz", 9000, 200, "updated.jpg", new ArrayList<>(categories));

        int result = productRepository.update(updated);

        assertThat(result).isEqualTo(1);
        Optional<Product> found = productRepository.findById(productId);
        assertThat(found).isPresent();
        assertThat(found.get().getCategories()).isNotEmpty();
    }

    @Test
    @Order(14)
    void updateStock_increaseStock_success() {
        int productId = saveTestProduct();

        int result = productRepository.updateStock(productId, 50);

        assertThat(result).isEqualTo(1);
        Optional<Product> found = productRepository.findById(productId);
        assertThat(found.get().getProductStock()).isEqualTo(TEST_PRODUCT_STOCK + 50);
    }

    @Test
    @Order(15)
    void updateStock_decreaseStock_success() {
        int productId = saveTestProduct();

        int result = productRepository.updateStock(productId, -30);

        assertThat(result).isEqualTo(1);
        Optional<Product> found = productRepository.findById(productId);
        assertThat(found.get().getProductStock()).isEqualTo(TEST_PRODUCT_STOCK - 30);
    }

    @Test
    @Order(16)
    void deleteByProductId_success() {
        int productId = saveTestProduct();

        int result = productRepository.deleteByProductId(productId);

        assertThat(result).isEqualTo(1);
        assertThat(productRepository.findById(productId)).isEmpty();
    }

    @Test
    @Order(17)
    void count_increasesAfterSave() {
        int before = productRepository.count();
        productRepository.save(buildProduct());

        int after = productRepository.count();

        assertThat(after).isEqualTo(before + 1);
    }

    @Test
    @Order(18)
    void countByKeyword_success() {
        productRepository.save(buildProduct());

        int count = productRepository.countByKeyword("테스트상품_unique");

        assertThat(count).isGreaterThanOrEqualTo(1);
    }

    @Test
    @Order(19)
    void countByKeyword_noMatch_returnsZero() {
        int count = productRepository.countByKeyword("존재하지않는상품명_xyz_99999");

        assertThat(count).isEqualTo(0);
    }

    @Test
    @Order(20)
    void countByCategoryId_success() {
        productRepository.save(buildProductWithCategory());

        int count = productRepository.countByCategoryId(testCategoryId);

        assertThat(count).isGreaterThanOrEqualTo(1);
    }

    @Test
    @Order(21)
    void countByCategoryId_notExistCategory_returnsZero() {
        int count = productRepository.countByCategoryId(-999);

        assertThat(count).isEqualTo(0);
    }
}