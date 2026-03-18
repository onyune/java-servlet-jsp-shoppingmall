package com.nhnacademy.shoppingmall.order.repository_order.impl;

import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository_order.OrderRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    @Autowired
    private DataSource dataSource;

    @Override
    public int save(Order order) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "insert into Orders(order_date, total_amount, used_point, saved_point, status, user_id) values(?, ?, ?, ?, ?, ?)";

        try(PreparedStatement psmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ){
            psmt.setTimestamp(1, Timestamp.valueOf(order.getOrderDate()));
            psmt.setInt(2, order.getTotalAmount());
            psmt.setInt(3, order.getUsedPoint());
            psmt.setInt(4, order.getSavedPoint());
            psmt.setString(5, order.getStatus());
            psmt.setString(6, order.getUserId());

            psmt.executeUpdate();


            try(ResultSet rs = psmt.getGeneratedKeys()){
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
    public List<Order> findAllByUserId(String userId, int offset, int limit) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select * from Orders where user_id=? order by order_date DESC LIMIT ?, ?";

        List<Order> orderList = new ArrayList<>();
        try(PreparedStatement psmt = connection.prepareStatement(sql);
            ){

            psmt.setString(1, userId);
            psmt.setInt(2, offset);
            psmt.setInt(3, limit);
            try( ResultSet rs = psmt.executeQuery();){
                while(rs.next()){
                    Order order = new Order(
                            rs.getInt("order_id"),
                            rs.getTimestamp("order_date").toLocalDateTime(),
                            rs.getInt("total_amount"),
                            rs.getInt("used_point"),
                            rs.getInt("saved_point"),
                            rs.getString("status"),
                            rs.getString("user_id")
                    );
                    orderList.add(order);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return orderList;
    }

    @Override
    public Optional<Order> findById(int orderId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select * from Orders where order_id=?";

        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            psmt.setInt(1, orderId);
            try( ResultSet rs = psmt.executeQuery();){
                if(rs.next()){
                    Order order = new Order(
                            rs.getInt("order_id"),
                            rs.getTimestamp("order_date").toLocalDateTime(),
                            rs.getInt("total_amount"),
                            rs.getInt("used_point"),
                            rs.getInt("saved_point"),
                            rs.getString("status"),
                            rs.getString("user_id")
                    );
                    return Optional.of(order);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return Optional.empty();
    }

    @Override
    public List<Order> findAll(int offset, int limit) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select * from Orders order by order_date DESC LIMIT ? OFFSET ?";

        List<Order> orderList = new ArrayList<>();
        try(PreparedStatement psmt = connection.prepareStatement(sql);
        ){
            psmt.setInt(1, limit);
            psmt.setInt(2, offset);
            try( ResultSet rs = psmt.executeQuery();){
                while(rs.next()){
                    Order order = new Order(
                            rs.getInt("order_id"),
                            rs.getTimestamp("order_date").toLocalDateTime(),
                            rs.getInt("total_amount"),
                            rs.getInt("used_point"),
                            rs.getInt("saved_point"),
                            rs.getString("status"),
                            rs.getString("user_id")
                    );
                    orderList.add(order);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return orderList;
    }

    @Override
    public int count() {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) FROM Orders";
        try (PreparedStatement psmt = connection.prepareStatement(sql);
             ResultSet rs = psmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public int countByUserId(String userId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select COUNT(*) from Orders where user_id=?";
        try(PreparedStatement psmt = connection.prepareStatement(sql);){
            psmt.setString(1, userId);
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return 0;
    }

    @Override
    public int countById(int orderId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select COUNT(*) from Orders where order_id=?";
        try(PreparedStatement psmt = connection.prepareStatement(sql);){
            psmt.setInt(1, orderId);
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return 0;
    }

    @Override
    public List<Order> findAllBySearch(String searchType, String keyword, int offset, int limit) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT * FROM Orders WHERE ";

        if ("orderId".equals(searchType)) {
            sql += "order_id = ? ";
        } else if ("userId".equals(searchType)) {
            sql += "user_id LIKE ? ";
        } else if ("totalAmount".equals(searchType)) {
            sql += "total_amount >= ? ";
        }
        sql += "ORDER BY order_date DESC LIMIT ?, ?";

        List<Order> orderList = new ArrayList<>();
        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            if ("orderId".equals(searchType) || "totalAmount".equals(searchType)) {
                try {
                    psmt.setInt(1, Integer.parseInt(keyword));
                } catch (NumberFormatException e) {
                    psmt.setInt(1, -1);
                }
            } else if ("userId".equals(searchType)) {
                psmt.setString(1, "%" + keyword + "%");
            }

            psmt.setInt(2, offset);
            psmt.setInt(3, limit);

            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    Order order = new Order(
                            rs.getInt("order_id"),
                            rs.getTimestamp("order_date").toLocalDateTime(),
                            rs.getInt("total_amount"),
                            rs.getInt("used_point"),
                            rs.getInt("saved_point"),
                            rs.getString("status"),
                            rs.getString("user_id")
                    );
                    orderList.add(order);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return orderList;
    }

    @Override
    public int countBySearch(String searchType, String keyword) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) FROM Orders WHERE ";

        if ("orderId".equals(searchType)) {
            sql += "order_id = ?";
        } else if ("userId".equals(searchType)) {
            sql += "user_id LIKE ?";
        } else if ("totalAmount".equals(searchType)) {
            sql += "total_amount >= ?";
        }

        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            if ("orderId".equals(searchType) || "totalAmount".equals(searchType)) {
                try {
                    psmt.setInt(1, Integer.parseInt(keyword));
                } catch (NumberFormatException e) {
                    psmt.setInt(1, -1);
                }
            } else if ("userId".equals(searchType)) {
                psmt.setString(1, "%" + keyword + "%");
            }

            try (ResultSet rs = psmt.executeQuery()) {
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
}
