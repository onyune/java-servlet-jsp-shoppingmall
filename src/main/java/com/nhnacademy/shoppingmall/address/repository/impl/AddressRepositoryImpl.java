package com.nhnacademy.shoppingmall.address.repository.impl;

import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.address.repository.AddressRepository;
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
public class AddressRepositoryImpl implements AddressRepository {
    @Autowired
    private DataSource dataSource;

    @Override
    public List<Address> findByUserId(String userId) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT address_id, address, user_id FROM Addresses WHERE user_id=?";
        List<Address> addresses = new ArrayList<>();
        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1, userId);
            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    addresses.add(mapRow(rs));
                }
                return addresses;
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public Optional<Address> findById(int addressId) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT address_id, address, user_id FROM Addresses WHERE address_id=?";
        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setInt(1, addressId);

            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return Optional.of(mapRow(rs));
                }
                return Optional.empty();
            }

        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public int save(Address address) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "INSERT INTO Addresses(address, user_id) values (?, ?)";
        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1, address.getAddress());
            psmt.setString(2, address.getUserId());
            return psmt.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public int update(Address address) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "UPDATE Addresses SET address=? WHERE address_id=?";
        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setString(1, address.getAddress());
            psmt.setInt(2, address.getAddressId());
            return psmt.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public int deleteById(int addressId) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "DELETE FROM Addresses WHERE address_id=?";
        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setInt(1, addressId);
            return psmt.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(conn,dataSource);
        }
    }

    @Override
    public int countById(int addressId) {
        Connection conn = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT COUNT(*) as cnt FROM Addresses WHERE address_id=? ";
        try(PreparedStatement psmt = conn.prepareStatement(sql)){
            psmt.setInt(1, addressId);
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

    private Address mapRow(ResultSet rs) throws SQLException{
        return new Address(
                rs.getInt("address_id"),
                rs.getString("address"),
                rs.getString("user_id")
        );
    }
}
