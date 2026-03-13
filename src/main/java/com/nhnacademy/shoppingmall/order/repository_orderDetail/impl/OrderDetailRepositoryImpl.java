package com.nhnacademy.shoppingmall.order.repository_orderDetail.impl;

import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class OrderDetailRepositoryImpl implements OrderDetailRepository {
    @Override
    public int save(OrderDetail orderDetail) {
        Connection connection = DbConnectionThreadLocal.getConnection();
        String sql = "insert into Order_Details(quantity, unit_price, item_total_amount, order_id, products_id) values(?, ?, ?, ?, ?)";

        try(PreparedStatement psmt = connection.prepareStatement(sql)
            ;){
            psmt.setInt(1, orderDetail.getQuantity());
            psmt.setInt(2, orderDetail.getUnitPrice());
            psmt.setInt(3, orderDetail.getItemTotalAmount());
            psmt.setInt(4, orderDetail.getOrderId());
            psmt.setInt(5, orderDetail.getProductsId());

            return psmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
