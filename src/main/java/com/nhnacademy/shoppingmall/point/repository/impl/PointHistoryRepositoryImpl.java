package com.nhnacademy.shoppingmall.point.repository.impl;

import com.nhnacademy.shoppingmall.point.domain.PointHistory;
import com.nhnacademy.shoppingmall.point.domain.PointHistory.PointType;
import com.nhnacademy.shoppingmall.point.repository.PointHistoryRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Repository
public class PointHistoryRepositoryImpl implements PointHistoryRepository {
    @Autowired
    private DataSource dataSource;
    @Override
    public int save(PointHistory pointHistory) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "INSERT INTO Point_Histories(user_id, order_id, point_type, amount, created_at, comment) VALUES (?,?,?,?,?,?)";

        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1, pointHistory.getUserId());
            psmt.setObject(2, pointHistory.getOrderId());
            psmt.setString(3, pointHistory.getPointType().name());
            psmt.setInt(4, pointHistory.getAmount());
            psmt.setTimestamp(5, Timestamp.valueOf(pointHistory.getCreatedAt()));
            psmt.setString(6, pointHistory.getComment());
            return psmt.executeUpdate();
        }catch(SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public List<PointHistory> findByUserId(String userId, int offset, int pageSize) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT point_id, user_id, order_id, point_type, amount, created_at, comment "
                + "FROM Point_Histories WHERE user_id=? "
                + "ORDER BY created_at DESC "
                + "LIMIT ? OFFSET ?";
        List<PointHistory> histories = new ArrayList<>();

        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1, userId);
            psmt.setInt(2, pageSize);
            psmt.setInt(3, offset);
            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    histories.add(new PointHistory(rs.getInt("point_id"),
                                    rs.getInt("amount"),
                            PointType.valueOf(rs.getString("point_type")),
                            rs.getTimestamp("created_at").toLocalDateTime(),
                            rs.getString("user_id"),
                            (Integer) rs.getObject("order_id"),
                            rs.getString("comment")
                            ));
                }
                return histories;
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public int countByUserId(String userId) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) as cnt FROM Point_Histories WHERE user_id=?";

        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1, userId);
            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return rs.getInt("cnt");
                }
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
        return 0;
    }
}
