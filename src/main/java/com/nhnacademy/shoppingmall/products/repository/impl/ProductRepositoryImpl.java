package com.nhnacademy.shoppingmall.products.repository.impl;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.ProductRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepositoryImpl implements ProductRepository {

    @Override
    public int updateStock(int productId, int quantityChange) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "update Products set product_stock = product_stock + ? where products_id=?";
        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            psmt.setInt(1, quantityChange);
            psmt.setInt(2, productId);
            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> findAll(int offset, int pageSize) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "select p.products_id, p.product_name, p.product_price, p.product_stock, p.product_image, pc.category_id " +
                "from Products p " +
                "left join products_category pc on p.products_id = pc.products_id " +
                "order by p.products_id DESC "
                + "LIMIT ? OFFSET ?";

        List<Product> productList = new ArrayList<>();

        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            psmt.setInt(1, pageSize);
            psmt.setInt(2, offset);

            try(ResultSet rs = psmt.executeQuery();){
                while(rs.next()){
                    Product product = new Product(
                            rs.getInt("products_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("product_image"),
                            rs.getInt("category_id")
                    );
                    productList.add(product);
                }
                return productList;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int save(Product product) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "insert into Products(product_name, product_price, product_stock, product_image) values(?, ?, ?, ?)";

        try(PreparedStatement psmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ){

            psmt.setString(1, product.getProductName());
            psmt.setInt(2, product.getProductPrice());
            psmt.setInt(3, product.getProductStock());
            psmt.setString(4, product.getProductImage());

            int result = psmt.executeUpdate();

            try(ResultSet rs = psmt.getGeneratedKeys()){
                if(rs.next()){
                    int generatedProductId = rs.getInt(1);
                    String sql2= "insert into products_category(products_id, category_id) values(?, ?)";
                    try(PreparedStatement psmt2 = connection.prepareStatement(sql2)){
                        psmt2.setInt(1, generatedProductId);
                        psmt2.setInt(2, product.getCategoryId());
                        psmt2.executeUpdate();
                    }
                }
            }

            return result;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Product> findById(int productId) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "select p.products_id, p.product_name, p.product_price, p.product_stock, p.product_image, pc.category_id " +
                "from Products p " +
                "left join products_category pc on p.products_id = pc.products_id " +
                "where p.products_id = ?";

        ResultSet rs = null;
        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            psmt.setInt(1, productId);
            rs = psmt.executeQuery();

            if(rs.next()){
                Product product = new Product(
                        rs.getInt("products_id"),
                        rs.getString("product_name"),
                        rs.getInt("product_price"),
                        rs.getInt("product_stock"),
                        rs.getString("product_image"),
                        rs.getInt("category_id")
                );
                return Optional.of(product);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    @Override
    public int update(Product product) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql1 = "update Products set product_name=?, product_price=?, product_stock=?, product_image=? where products_Id=?";
        String sql2 = "update products_category set category_id=? where products_id=?";
        try{
            try(PreparedStatement psmt = connection.prepareStatement(sql1);
            ){
                psmt.setString(1, product.getProductName());
                psmt.setInt(2, product.getProductPrice());
                psmt.setInt(3, product.getProductStock());
                psmt.setString(4, product.getProductImage());
                psmt.setInt(5, product.getProductId());
                psmt.executeUpdate();
            }
            try(PreparedStatement psmt2 = connection.prepareStatement(sql2);
            ){
                psmt2.setInt(1, product.getCategoryId());
                psmt2.setInt(2, product.getProductId());
                return psmt2.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteByProductId(int productId) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql1= "delete from products_category where products_id=?";
        String sql2 = "delete from Products where products_id=?";

        try {
            try (PreparedStatement psmt1 = connection.prepareStatement(sql1);
            ) {
                psmt1.setInt(1, productId);
                psmt1.executeUpdate();
            }
            try (PreparedStatement psmt2 = connection.prepareStatement(sql2);) {
                psmt2.setInt(1, productId);
                return psmt2.executeUpdate();
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }

    }


    @Override
    public int count() {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "select count(*) from Products";
        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return 0;
    }
}
