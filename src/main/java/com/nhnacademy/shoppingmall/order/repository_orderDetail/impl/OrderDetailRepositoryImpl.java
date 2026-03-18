package com.nhnacademy.shoppingmall.order.repository_orderDetail.impl;

import com.nhnacademy.shoppingmall.cart.CartItem;
import com.nhnacademy.shoppingmall.order.domain.OrderDetail;
import com.nhnacademy.shoppingmall.order.repository_orderDetail.OrderDetailRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
public class OrderDetailRepositoryImpl implements OrderDetailRepository {
    @Autowired
    private DataSource dataSource;

    @Override
    public int save(OrderDetail orderDetail) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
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
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public List<CartItem> findByOrderId(int orderId, int offset, int pageSize) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT p.products_id, p.product_name, p.product_price, p.product_image, od.quantity "
                + "                FROM Order_Details od "
                + "                JOIN Products p ON od.products_id=p.products_id "
                + "                WHERE order_id=? "
                + "ORDER BY product_name "
                + "LIMIT ? OFFSET ?";
        List<CartItem> orderDetails = new ArrayList<>();
        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setInt(1, orderId);
            psmt.setInt(2, pageSize);
            psmt.setInt(3, offset);


            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    orderDetails.add(new CartItem(rs.getInt("products_id"),
                            rs.getString("product_name"),
                            rs.getInt("product_price"),
                            rs.getString("product_image"),
                            rs.getInt("quantity")));
                }
                return orderDetails;
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int countByOrderId(int orderId) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) as cnt FROM Order_Details WHERE order_id=?";

        try(PreparedStatement psmt = connection.prepareStatement(sql)){
            psmt.setInt(1, orderId);

            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return rs.getInt("cnt");
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return 0;
    }
}
