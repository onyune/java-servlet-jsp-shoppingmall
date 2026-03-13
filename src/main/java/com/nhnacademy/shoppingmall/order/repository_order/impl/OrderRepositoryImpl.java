package com.nhnacademy.shoppingmall.order.repository_order.impl;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.order.domain.Order;
import com.nhnacademy.shoppingmall.order.repository_order.OrderRepository;
import org.eclipse.tags.shaded.org.apache.xpath.operations.Or;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderRepositoryImpl implements OrderRepository {
    @Override
    public int save(Order order) {
        Connection connection = DbConnectionThreadLocal.getConnection();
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
        }
        return 0;
    }

    @Override
    public List<Order> findAllByUserId(String userId, int offset, int limit) {
        Connection connection = DbConnectionThreadLocal.getConnection();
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
        }
        return orderList;
    }

    @Override
    public int countByUserId(String userId) {
        String sql = "select COUNT(*) from Orders where user_id=?";
        try(Connection connection = DbConnectionThreadLocal.getConnection();){
            PreparedStatement psmt = connection.prepareStatement(sql);
            psmt.setString(1, userId);
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public List<Order> findAllOrders(int offset, int limit) {
        List<Order> orderList = new ArrayList<>();
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "select * from Orders order by order_date DESC LIMIT ?, ?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setInt(1, offset);
            psmt.setInt(2, limit);

            try(ResultSet rs = psmt.executeQuery()){
                while (rs.next()){
                    Order order = new Order();

                    order.setOrderId(rs.getInt("order_id"));
                    order.setUserId(rs.getString("user_id"));
                    order.setTotalAmount(rs.getInt("total_amount"));
                    order.setUsedPoint(rs.getInt("used_point"));
                    order.setSavedPoint(rs.getInt("saved_point"));
                    Timestamp timestamp = rs.getTimestamp("order_date");
                    if(timestamp !=null){
                        order.setOrderDate(timestamp.toLocalDateTime());
                    }
                    order.setStatus(rs.getString("status"));

                    orderList.add(order);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return orderList;
    }

    @Override
    public int countAllOrders() {
        int count = 0;
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "select count(*) from Orders";

        try(PreparedStatement psmt = connection.prepareStatement(sql);
            ResultSet rs = psmt.executeQuery()
            ){
            if(rs.next()){
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return count;
    }
}










