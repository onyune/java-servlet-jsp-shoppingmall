package com.nhnacademy.shoppingmall.products.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.exception.ProductNotFoundException;
import com.nhnacademy.shoppingmall.products.repository.ProductRepository;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProductServiceImplTest {

    @Mock
    ProductRepository productRepository;

    @InjectMocks
    ProductServiceImpl productService;

    static final int TEST_PRODUCT_ID = 1;
    static final String TEST_PRODUCT_NAME = "테스트상품";
    static final int TEST_PRODUCT_PRICE = 5000;
    static final int TEST_PRODUCT_STOCK = 100;

    private Product buildProduct() {
        return new Product(TEST_PRODUCT_ID, TEST_PRODUCT_NAME, TEST_PRODUCT_PRICE, TEST_PRODUCT_STOCK, "test.jpg", new ArrayList<>());
    }


    @Test
    @Order(1)
    void updateStock_success() {
        when(productRepository.updateStock(TEST_PRODUCT_ID, 10)).thenReturn(1);

        assertThatCode(() -> productService.updateStock(TEST_PRODUCT_ID, 10))
                .doesNotThrowAnyException();

        verify(productRepository, times(1)).updateStock(TEST_PRODUCT_ID, 10);
    }


    @Test
    @Order(2)
    void getAllProducts_success() {
        List<Product> mockList = List.of(buildProduct());
        when(productRepository.findAll(0, 10)).thenReturn(mockList);
        when(productRepository.count()).thenReturn(1);

        Page<Product> result = productService.getAllProducts(1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(productRepository, times(1)).findAll(0, 10);
        verify(productRepository, times(1)).count();
    }

    @Test
    @Order(3)
    void getAllProducts_secondPage_offsetCalculation() {
        List<Product> mockList = List.of(buildProduct());
        when(productRepository.findAll(10, 10)).thenReturn(mockList);
        when(productRepository.count()).thenReturn(11);

        Page<Product> result = productService.getAllProducts(2, 10);

        assertThat(result.getContent()).hasSize(1);

        verify(productRepository, times(1)).findAll(10, 10);
    }


    @Test
    @Order(4)
    void getProductsByKeyword_success() {
        List<Product> mockList = List.of(buildProduct());
        when(productRepository.findByKeyword("테스트", 0, 10)).thenReturn(mockList);
        when(productRepository.countByKeyword("테스트")).thenReturn(1);

        Page<Product> result = productService.getProductsByKeyword("테스트", 1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(productRepository, times(1)).findByKeyword("테스트", 0, 10);
        verify(productRepository, times(1)).countByKeyword("테스트");
    }

    @Test
    @Order(5)
    void getProductsByKeyword_noMatch_returnsEmptyPage() {
        when(productRepository.findByKeyword("없는상품", 0, 10)).thenReturn(List.of());
        when(productRepository.countByKeyword("없는상품")).thenReturn(0);

        Page<Product> result = productService.getProductsByKeyword("없는상품", 1, 10);

        assertThat(result.getContent()).isEmpty();
        assertThat(result.getTotalCount()).isEqualTo(0);
    }


    @Test
    @Order(6)
    void getProductsByCategory_success() {
        List<Product> mockList = List.of(buildProduct());
        when(productRepository.findByCategoryId(1, 0, 10)).thenReturn(mockList);
        when(productRepository.countByCategoryId(1)).thenReturn(1);

        Page<Product> result = productService.getProductsByCategory(1, 1, 10);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalCount()).isEqualTo(1);
        verify(productRepository, times(1)).findByCategoryId(1, 0, 10);
        verify(productRepository, times(1)).countByCategoryId(1);
    }


    @Test
    @Order(7)
    void createProduct_success() {
        Product product = buildProduct();
        when(productRepository.save(product)).thenReturn(1);

        assertThatCode(() -> productService.createProduct(product))
                .doesNotThrowAnyException();

        verify(productRepository, times(1)).save(product);
    }

    @Test
    @Order(8)
    void createProduct_nullProductName_throwsIllegalArgumentException() {
        Product product = new Product(0, null, TEST_PRODUCT_PRICE, TEST_PRODUCT_STOCK, "test.jpg", new ArrayList<>());

        assertThatThrownBy(() -> productService.createProduct(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상품 이름은 필수 항목입니다.");

        verify(productRepository, never()).save(any());
    }

    @Test
    @Order(9)
    void createProduct_blankProductName_throwsIllegalArgumentException() {
        Product product = new Product(0, "  ", TEST_PRODUCT_PRICE, TEST_PRODUCT_STOCK, "test.jpg", new ArrayList<>());

        assertThatThrownBy(() -> productService.createProduct(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상품 이름은 필수 항목입니다.");

        verify(productRepository, never()).save(any());
    }

    @Test
    @Order(10)
    void createProduct_negativePrice_throwsIllegalArgumentException() {
        Product product = new Product(0, TEST_PRODUCT_NAME, -1, TEST_PRODUCT_STOCK, "test.jpg", new ArrayList<>());

        assertThatThrownBy(() -> productService.createProduct(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("상품 가격은 0원 이상이어야 합니다.");

        verify(productRepository, never()).save(any());
    }

    @Test
    @Order(11)
    void createProduct_negativeStock_throwsIllegalArgumentException() {
        Product product = new Product(0, TEST_PRODUCT_NAME, TEST_PRODUCT_PRICE, -1, "test.jpg", new ArrayList<>());

        assertThatThrownBy(() -> productService.createProduct(product))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("재고 수량은 0개 이상이어야 합니다.");

        verify(productRepository, never()).save(any());
    }

    @Test
    @Order(12)
    void createProduct_zeroPriceAndStock_success() {
        Product product = new Product(0, TEST_PRODUCT_NAME, 0, 0, "test.jpg", new ArrayList<>());
        when(productRepository.save(product)).thenReturn(1);

        assertThatCode(() -> productService.createProduct(product))
                .doesNotThrowAnyException();

        verify(productRepository, times(1)).save(product);
    }


    @Test
    @Order(13)
    void getProduct_success() {
        when(productRepository.findById(TEST_PRODUCT_ID)).thenReturn(Optional.of(buildProduct()));

        Product result = productService.getProduct(TEST_PRODUCT_ID);

        assertThat(result).isNotNull();
        assertThat(result.getProductId()).isEqualTo(TEST_PRODUCT_ID);
        assertThat(result.getProductName()).isEqualTo(TEST_PRODUCT_NAME);
        verify(productRepository, times(1)).findById(TEST_PRODUCT_ID);
    }

    @Test
    @Order(14)
    void getProduct_invalidId_throwsInvalidParameterException() {
        assertThatThrownBy(() -> productService.getProduct(0))
                .isInstanceOf(InvalidParameterException.class);

        verify(productRepository, never()).findById(anyInt());
    }

    @Test
    @Order(15)
    void getProduct_negativeId_throwsInvalidParameterException() {
        assertThatThrownBy(() -> productService.getProduct(-1))
                .isInstanceOf(InvalidParameterException.class);

        verify(productRepository, never()).findById(anyInt());
    }

    @Test
    @Order(16)
    void getProduct_notFound_throwsProductNotFoundException() {
        when(productRepository.findById(TEST_PRODUCT_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.getProduct(TEST_PRODUCT_ID))
                .isInstanceOf(ProductNotFoundException.class);
    }


    @Test
    @Order(17)
    void updateProduct_success() {
        Product product = buildProduct();
        when(productRepository.findById(TEST_PRODUCT_ID)).thenReturn(Optional.of(product));
        when(productRepository.update(product)).thenReturn(1);

        assertThatCode(() -> productService.updateProduct(product))
                .doesNotThrowAnyException();

        verify(productRepository, times(1)).update(product);
    }

    @Test
    @Order(18)
    void updateProduct_nullProduct_throwsInvalidParameterException() {
        assertThatThrownBy(() -> productService.updateProduct(null))
                .isInstanceOf(InvalidParameterException.class);

        verify(productRepository, never()).update(any());
    }

    @Test
    @Order(19)
    void updateProduct_invalidProductId_throwsInvalidParameterException() {
        Product product = new Product(0, TEST_PRODUCT_NAME, TEST_PRODUCT_PRICE, TEST_PRODUCT_STOCK, "test.jpg", new ArrayList<>());

        assertThatThrownBy(() -> productService.updateProduct(product))
                .isInstanceOf(InvalidParameterException.class);

        verify(productRepository, never()).update(any());
    }

    @Test
    @Order(20)
    void updateProduct_notFound_throwsProductNotFoundException() {
        Product product = buildProduct();
        when(productRepository.findById(TEST_PRODUCT_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.updateProduct(product))
                .isInstanceOf(ProductNotFoundException.class);

        verify(productRepository, never()).update(any());
    }


    @Test
    @Order(21)
    void deleteProduct_success() {
        when(productRepository.findById(TEST_PRODUCT_ID)).thenReturn(Optional.of(buildProduct()));
        when(productRepository.deleteByProductId(TEST_PRODUCT_ID)).thenReturn(1);

        assertThatCode(() -> productService.deleteProduct(TEST_PRODUCT_ID))
                .doesNotThrowAnyException();

        verify(productRepository, times(1)).deleteByProductId(TEST_PRODUCT_ID);
    }

    @Test
    @Order(22)
    void deleteProduct_invalidId_throwsInvalidParameterException() {
        assertThatThrownBy(() -> productService.deleteProduct(0))
                .isInstanceOf(InvalidParameterException.class);

        verify(productRepository, never()).deleteByProductId(anyInt());
    }

    @Test
    @Order(23)
    void deleteProduct_negativeId_throwsInvalidParameterException() {
        assertThatThrownBy(() -> productService.deleteProduct(-1))
                .isInstanceOf(InvalidParameterException.class);

        verify(productRepository, never()).deleteByProductId(anyInt());
    }

    @Test
    @Order(24)
    void deleteProduct_notFound_throwsProductNotFoundException() {
        when(productRepository.findById(TEST_PRODUCT_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> productService.deleteProduct(TEST_PRODUCT_ID))
                .isInstanceOf(ProductNotFoundException.class);

        verify(productRepository, never()).deleteByProductId(anyInt());
    }


    @Test
    @Order(25)
    void getTotalCount_success() {
        when(productRepository.count()).thenReturn(10);

        int result = productService.getTotalCount();

        assertThat(result).isEqualTo(10);
        verify(productRepository, times(1)).count();
    }
}