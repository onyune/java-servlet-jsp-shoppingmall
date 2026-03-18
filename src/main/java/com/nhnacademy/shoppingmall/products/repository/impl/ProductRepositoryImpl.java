package com.nhnacademy.shoppingmall.products.repository.impl;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.products.domain.Product;
import com.nhnacademy.shoppingmall.products.repository.ProductRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepositoryImpl implements ProductRepository {
    @Autowired
    private DataSource dataSource;
    @Override
    public int updateStock(int productId, int quantityChange) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "update Products set product_stock = product_stock + ? where products_id=?";
        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            psmt.setInt(1, quantityChange);
            psmt.setInt(2, productId);
            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public List<Product> findAll(int offset, int pageSize) {
        Connection connection = DataSourceUtils.getConnection(dataSource);

        String productSql = "SELECT * FROM Products ORDER BY products_id DESC LIMIT ? OFFSET ?";

        String categorySql = "SELECT c.category_id, c.category_name " +
                "FROM products_category pc " +
                "JOIN Categories c ON pc.category_id = c.category_id " +
                "WHERE pc.products_id = ?";

        List<Product> productList = new ArrayList<>();

        try (PreparedStatement psmt = connection.prepareStatement(productSql)) {
            psmt.setInt(1, pageSize);
            psmt.setInt(2, offset);

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getInt("products_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("product_image"),
                            new ArrayList<>()
                    );

                    try (PreparedStatement catPsmt = connection.prepareStatement(categorySql)) {
                        catPsmt.setInt(1, product.getProductId());
                        try (ResultSet catRs = catPsmt.executeQuery()) {
                            while (catRs.next()) {
                                product.getCategories().add(new Category(
                                        catRs.getInt("category_id"),
                                        catRs.getString("category_name")
                                ));
                            }
                        }
                    }
                    productList.add(product);
                }
                return productList;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public List<Product> findByKeyword(String keyword, int offset, int pageSize) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String productSql = "SELECT * FROM Products WHERE product_name LIKE ? ORDER BY products_id DESC LIMIT ? OFFSET ?";

        String categorySql = "SELECT c.category_id, c.category_name " +
                "FROM products_category pc " +
                "JOIN Categories c ON pc.category_id = c.category_id " +
                "WHERE pc.products_id = ?";

        List<Product> productList = new ArrayList<>();

        try (PreparedStatement psmt = connection.prepareStatement(productSql)) {
            psmt.setString(1, "%"+keyword+"%");
            psmt.setInt(2, pageSize);
            psmt.setInt(3, offset);

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    Product product = new Product(
                            rs.getInt("products_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getInt("product_stock"),
                            rs.getString("product_image"),
                            new ArrayList<>()
                    );

                    try (PreparedStatement catPsmt = connection.prepareStatement(categorySql)) {
                        catPsmt.setInt(1, product.getProductId());
                        try (ResultSet catRs = catPsmt.executeQuery()) {
                            while (catRs.next()) {
                                product.getCategories().add(new Category(
                                        catRs.getInt("category_id"),
                                        catRs.getString("category_name")
                                ));
                            }
                        }
                    }
                    productList.add(product);
                }
                return productList;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int save(Product product) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "INSERT INTO Products(product_name, product_price, product_stock, product_image) VALUES(?, ?, ?, ?)";

        try (PreparedStatement psmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            psmt.setString(1, product.getProductName());
            psmt.setInt(2, product.getProductPrice());
            psmt.setInt(3, product.getProductStock());
            psmt.setString(4, product.getProductImage());

            int result = psmt.executeUpdate();

            try (ResultSet rs = psmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int generatedProductId = rs.getInt(1);
                    String sql2 = "INSERT INTO products_category(products_id, category_id) VALUES(?, ?)";

                    try (PreparedStatement psmt2 = connection.prepareStatement(sql2)) {
                        if (product.getCategories() != null) {
                            for (Category category : product.getCategories()) {
                                psmt2.setInt(1, generatedProductId);
                                psmt2.setInt(2, category.getCategoryId());
                                psmt2.executeUpdate();
                            }
                        }
                    }
                }
            }
            return result;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public Optional<Product> findById(int productId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT p.*, c.category_id, c.category_name " +
                "FROM Products p " +
                "LEFT JOIN products_category pc ON p.products_id = pc.products_id " +
                "LEFT JOIN Categories c ON pc.category_id = c.category_id " +
                "WHERE p.products_id = ?";

        Product product = null;

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, productId);
            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    if (product == null) {
                        product = new Product(
                                rs.getInt("products_id"),
                                rs.getString("product_name"),
                                rs.getInt("product_price"),
                                rs.getInt("product_stock"),
                                rs.getString("product_image"),
                                new ArrayList<>() // 빈 리스트
                        );
                    }

                    int catId = rs.getInt("category_id");
                    if (!rs.wasNull()) {
                        product.getCategories().add(new Category(
                                catId,
                                rs.getString("category_name")
                        ));
                    }
                }
            }
            return Optional.ofNullable(product);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public List<Product> findByCategoryId(int categoryId, int offset, int pageSize) {
        Connection connection = DataSourceUtils.getConnection(dataSource);

        String sql = "SELECT p.*, c.category_id, c.category_name " +
                "FROM Products p " +
                "LEFT JOIN products_category pc ON p.products_id = pc.products_id " +
                "LEFT JOIN Categories c ON pc.category_id = c.category_id " +
                "WHERE c.category_id = ? " +
                "ORDER BY p.products_id " +
                "LIMIT ? OFFSET ?";

        Map<Integer, Product> productMap = new LinkedHashMap<>();

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, categoryId);
            psmt.setInt(2, pageSize);
            psmt.setInt(3, offset);

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    int productId = rs.getInt("products_id");

                    Product product = productMap.computeIfAbsent(productId, id -> {
                        try {
                            return new Product(
                                    id,
                                    rs.getString("product_name"),
                                    rs.getInt("product_price"),
                                    rs.getInt("product_stock"),
                                    rs.getString("product_image"),
                                    new ArrayList<>()
                            );
                        } catch (SQLException e) {
                            throw new RuntimeException(e);
                        }
                    });

                    int catId = rs.getInt("category_id");
                    if (!rs.wasNull()) {
                        product.getCategories().add(new Category(catId, rs.getString("category_name")));
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

        return new ArrayList<>(productMap.values());
    }

    @Override
    public int update(Product product) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql1 = "UPDATE Products SET product_name=?, product_price=?, product_stock=?, product_image=? WHERE products_id=?";
        String sqlDeleteCat = "DELETE FROM products_category WHERE products_id=?";
        String sqlInsertCat = "INSERT INTO products_category(products_id, category_id) VALUES(?, ?)";

        try {
            try (PreparedStatement psmt = connection.prepareStatement(sql1)) {
                psmt.setString(1, product.getProductName());
                psmt.setInt(2, product.getProductPrice());
                psmt.setInt(3, product.getProductStock());
                psmt.setString(4, product.getProductImage());
                psmt.setInt(5, product.getProductId());
                psmt.executeUpdate();
            }

            try (PreparedStatement psmtDel = connection.prepareStatement(sqlDeleteCat)) {
                psmtDel.setInt(1, product.getProductId());
                psmtDel.executeUpdate();
            }

            if (product.getCategories() != null && !product.getCategories().isEmpty()) {
                try (PreparedStatement psmtIns = connection.prepareStatement(sqlInsertCat)) {
                    for (Category category : product.getCategories()) {
                        psmtIns.setInt(1, product.getProductId());
                        psmtIns.setInt(2, category.getCategoryId());
                        psmtIns.executeUpdate();
                    }
                }
            }

            return 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int deleteByProductId(int productId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql1 = "DELETE FROM Order_Details WHERE products_id=?";
        String sql2 = "DELETE FROM products_category WHERE products_id=?";
        String sql3 = "DELETE FROM Products WHERE products_id=?";


        try {
            try (PreparedStatement psmt1 = connection.prepareStatement(sql1)) {
                psmt1.setInt(1, productId);
                psmt1.executeUpdate();
            }
            try (PreparedStatement psmt2 = connection.prepareStatement(sql2)) {
                psmt2.setInt(1, productId);
                psmt2.executeUpdate();
            }
            try(PreparedStatement psmt3 = connection.prepareStatement(sql3)){
                psmt3.setInt(1, productId);
                return psmt3.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int count() {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) FROM Products";
        try (PreparedStatement psmt = connection.prepareStatement(sql);
             ResultSet rs = psmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return 0;
    }

    @Override
    public int countByKeyword(String keyword) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) FROM Products WHERE product_name LIKE ?";
        try (PreparedStatement psmt = connection.prepareStatement(sql);
             ) {
            psmt.setString(1, "%"+keyword+"%");
            try(ResultSet rs = psmt.executeQuery()){
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return 0;
    }

    @Override
    public int countByCategoryId(int categoryId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(DISTINCT p.products_id) " +
                "FROM Products p " +
                "JOIN products_category pc ON p.products_id = pc.products_id " +
                "WHERE pc.category_id = ?";

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, categoryId);
            try (ResultSet rs = psmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return 0;
    }
}