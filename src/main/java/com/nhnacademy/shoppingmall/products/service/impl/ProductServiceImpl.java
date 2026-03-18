package com.nhnacademy.shoppingmall.products.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.exception.ProductNotFoundException;
import com.nhnacademy.shoppingmall.products.repository.ProductRepository;
import com.nhnacademy.shoppingmall.products.service.ProductService;

import java.security.InvalidParameterException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;


    @Override
    public void updateStock(int productId, int quantityChange) {
        productRepository.updateStock(productId, quantityChange);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Product> getAllProducts(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Product> products =  productRepository.findAll(offset, pageSize);
        int totalCount = productRepository.count();
        return new Page<>(products, totalCount);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Product> getProductsByKeyword(String keyword, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Product> products = productRepository.findByKeyword(keyword, offset, pageSize);
        int totalCount = productRepository.countByKeyword(keyword);
        return new Page<>(products, totalCount);
    }

    @Transactional(readOnly = true)
    @Override
    public Page<Product> getProductsByCategory(int categoryId, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Product> products = productRepository.findByCategoryId(categoryId, offset, pageSize);
        int totalCount = productRepository.countByCategoryId(categoryId); // totalCount 조회 필요
        return new Page<>(products, totalCount);
    }

    @Override
    public void createProduct(Product product) {
        if(product.getProductName() == null || product.getProductName().trim().isEmpty()){
            throw new IllegalArgumentException("상품 이름은 필수 항목입니다.");
        }
        if(product.getProductPrice() < 0){
            throw new IllegalArgumentException("상품 가격은 0원 이상이어야 합니다.");
        }
        if(product.getProductStock() < 0){
            throw new IllegalArgumentException("재고 수량은 0개 이상이어야 합니다.");
        }

        productRepository.save(product);
    }

    @Transactional(readOnly = true)
    @Override
    public Product getProduct(int productId) {
        if(productId <= 0){
            throw new InvalidParameterException("유효하지 않은 상품 번호입니다. (ID: " + productId + ")");
        }

        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    @Transactional(readOnly = true)
    @Override
    public Product findProduct(int productId) {
        if(productId <= 1){
            throw new InvalidParameterException("유효하지 않은 상품 번호입니다. (ID: " + productId);
        }

        return productRepository.findById(productId)
                .orElse(null);
    }

    @Override
    public void updateProduct(Product product) {
        if(product == null || product.getProductId() <= 0){
            throw new InvalidParameterException("수정할 상품 정보가 올바르지 않습니다.");
        }

        if(productRepository.findById(product.getProductId()).isEmpty()){
            throw new ProductNotFoundException(product.getProductId());
        }
        productRepository.update(product);
    }

    @Override
    public void deleteProduct(int productId) {
        if(productId <= 0){
            throw new InvalidParameterException("삭제할 상품 번호가 올바르지 않습니다. (ID: " + productId + ")");
        }

        if(productRepository.findById(productId).isEmpty()){
            throw new ProductNotFoundException(productId);
        }
        productRepository.deleteByProductId(productId);
    }

    @Transactional(readOnly = true)
    @Override
    public int getTotalCount() {
        return productRepository.count();
    }
}
