package com.nhnacademy.shoppingmall.products.service.impl;

import com.nhnacademy.shoppingmall.common.page.Page;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.exception.ProductNotFoundException;
import com.nhnacademy.shoppingmall.products.repository.ProductRepository;
import com.nhnacademy.shoppingmall.products.service.ProductService;
import java.util.List;

public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void updateStock(int productId, int quantityChange) {
        productRepository.updateStock(productId, quantityChange);
    }


    @Override
    public Page<Product> getAllProducts(int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Product> products =  productRepository.findAll(offset, pageSize);
        int totalCount = productRepository.count();
        return new Page<>(products, totalCount);
    }

    @Override
    public Page<Product> getProductsByKeyword(String keyword, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Product> products = productRepository.findByKeyword(keyword, offset, pageSize);
        int totalCount = productRepository.countByKeyword(keyword);
        return new Page<>(products, totalCount);
    }

    @Override
    public Page<Product> getProductsByCategory(int categoryId, int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        List<Product> products = productRepository.findByCategoryId(categoryId, offset, pageSize);
        int totalCount = productRepository.countByCategoryId(categoryId); // totalCount 조회 필요
        return new Page<>(products, totalCount);
    }

    @Override
    public void createProduct(Product product) {
        if(product.getProductPrice() < 0){
            throw new IllegalArgumentException("상품 가격은 0원 이상이어야 합니다.");
        }
        productRepository.save(product);
    }

    @Override
    public Product getProduct(int productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }
    @Override
    public Product findProduct(int productId) {
        return productRepository.findById(productId)
                .orElse(null);
    }

    @Override
    public void updateProduct(Product product) {
        if(productRepository.findById(product.getProductId()).isEmpty()){
            throw new ProductNotFoundException(product.getProductId());
        }
        productRepository.update(product);
    }

    @Override
    public void deleteProduct(int productId) {
        if(productRepository.findById(productId).isEmpty()){
            throw new ProductNotFoundException(productId);
        }
        productRepository.deleteByProductId(productId);
    }

    @Override
    public int getTotalCount() {
        return productRepository.count();
    }
}
