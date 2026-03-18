package com.nhnacademy.shoppingmall.categories.repository.impl;

import com.nhnacademy.shoppingmall.categories.domain.Category;
import com.nhnacademy.shoppingmall.categories.repository.CategoryRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
public class CategoryRepositoryImpl implements CategoryRepository {
    @Autowired
    private DataSource dataSource;

    @Override
    public List<Category> findAll() {
        Connection connection = DataSourceUtils.getConnection(dataSource);

        String sql = "select category_id, category_name from Categories ";
        List<Category> categoryList = new ArrayList<>();

        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    Category category = new Category(
                            rs.getInt("category_id"),
                            rs.getString("category_name")
                    );
                    categoryList.add(category);
                }

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

        return categoryList;
    }

    @Override
    public List<Category> findAllPage(int offset, int pageSize) {
        Connection connection = DataSourceUtils.getConnection(dataSource);

        String sql = "select category_id, category_name from Categories "
                + "ORDER BY category_name "
                + "LIMIT ? OFFSET ?";
        List<Category> categoryList = new ArrayList<>();

        try(PreparedStatement psmt = connection.prepareStatement(sql);
            ){
            psmt.setInt(1, pageSize);
            psmt.setInt(2, offset);
            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    Category category = new Category(
                            rs.getInt("category_id"),
                            rs.getString("category_name")
                    );
                    categoryList.add(category);
                }

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

        return categoryList;
    }

    @Override
    public Optional<Category> findById(int categoryId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT category_id, category_name FROM Categories WHERE category_id=?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setInt(1, categoryId);

            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return Optional.of(new Category(rs.getInt("category_id"), rs.getString("category_name")));
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return Optional.empty();
    }

    @Override
    public int save(Category category) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "INSERT INTO Categories(category_name) VALUES (?)";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setString(1, category.getCategoryName());
            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int update(Category category) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "UPDATE Categories SET category_name=? WHERE category_id=?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setString(1, category.getCategoryName());
            psmt.setInt(2, category.getCategoryId());
            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

    }

    @Override
    public int deleteById(int categoryId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "DELETE FROM Categories WHERE category_id = ?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setInt(1, categoryId);
            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int countById(int categoryId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) as cnt FROM Categories where category_id=?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setInt(1, categoryId);

            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return rs.getInt("cnt");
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
    public int count() {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select count(*) from Categories";
        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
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
    public boolean existsByName(String categoryName) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) FROM Categories WHERE category_name = ?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setString(1, categoryName);
            try(ResultSet rs = psmt.executeQuery()) {
                if(rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return false;
    }
}
