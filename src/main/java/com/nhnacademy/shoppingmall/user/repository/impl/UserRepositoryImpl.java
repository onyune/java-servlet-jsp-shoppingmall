package com.nhnacademy.shoppingmall.user.repository.impl;

import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.UserRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.sql.DataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.stereotype.Repository;

@Slf4j
@Repository
public class UserRepositoryImpl implements UserRepository {

    @Autowired
    private DataSource dataSource;

    @Override
    public Optional<User> findByUserIdAndUserPassword(String userId, String userPassword) {

        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select user_id, user_name, user_password, user_birth, user_auth, user_point, created_at, latest_login_at from Users where user_id=? and user_password =?";

        log.debug("sql:{}", sql);
        ResultSet rs = null;
        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setString(1, userId);
            psmt.setString(2, userPassword);
            rs = psmt.executeQuery();
            if (rs.next()) {
                User user = new User(
                        rs.getString("user_id"),
                        rs.getString("user_name"),
                        rs.getString("user_password"),
                        rs.getString("user_birth"),
                        User.Auth.valueOf(rs.getString("user_auth")),
                        rs.getInt("user_point"),
                        Objects.nonNull(rs.getTimestamp("created_at")) ? rs.getTimestamp("created_at").toLocalDateTime()
                                : null,
                        Objects.nonNull(rs.getTimestamp("latest_login_at")) ? rs.getTimestamp("latest_login_at")
                                .toLocalDateTime() : null
                );
                return Optional.of(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

        return Optional.empty();
    }

    @Override
    public Optional<User> findById(String userId) {
        //todo#3-2 회원조회
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select * from Users where user_id=?";

        ResultSet rs = null;
        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setString(1, userId);
            rs = psmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getString("user_id"),
                        rs.getString("user_name"),
                        rs.getString("user_password"),
                        rs.getString("user_birth"),
                        User.Auth.valueOf(rs.getString("user_auth")),
                        rs.getInt("user_point"),
                        Objects.nonNull(rs.getTimestamp("created_at")) ? rs.getTimestamp("created_at").toLocalDateTime()
                                : null,
                        Objects.nonNull(rs.getTimestamp("latest_login_at")) ? rs.getTimestamp("latest_login_at")
                                .toLocalDateTime() : null
                );
                return Optional.of(user);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return Optional.empty();
    }


    @Override
    public List<User> findAllSummaryWithPaging(int offset, int pageSize) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "SELECT user_id, user_name,  user_auth, created_at " +
                "FROM Users " +
                "ORDER BY user_auth ASC, created_at DESC " +
                "LIMIT ? OFFSET ?";
        List<User> users = new ArrayList<>();
        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
            psmt.setInt(1, pageSize);
            psmt.setInt(2, offset);
            try (ResultSet rs = psmt.executeQuery()) {
                while (rs.next()) {
                    users.add(new User(
                            rs.getString("user_id"),
                            rs.getString("user_name"),
                            null,
                            null,
                            User.Auth.valueOf(rs.getString("user_auth")),
                            0,
                            Objects.nonNull(rs.getTimestamp("created_at")) ? rs.getTimestamp("created_at")
                                    .toLocalDateTime() : null,
                            null
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
        return users;
    }

    @Override
    public int save(User user) {
        //todo#3-3 회원등록, executeUpdate()을 반환합니다.
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "insert into Users(user_id, user_name, user_password, user_birth, user_auth,user_point, created_at, latest_login_at) values(?,?,?,?,?,?,?,?)";

        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setString(1, user.getUserId());
            psmt.setString(2, user.getUserName());
            psmt.setString(3, user.getUserPassword());
            psmt.setString(4, user.getUserBirth());
            psmt.setString(5, user.getUserAuth().toString());
            psmt.setInt(6, user.getUserPoint());
            psmt.setObject(7, user.getCreatedAt());
            psmt.setObject(8, user.getLatestLoginAt());

            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

    }

    @Override
    public int deleteByUserId(String userId) {
        //todo#3-4 회원삭제, executeUpdate()을 반환합니다.
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sqlPoint = "DELETE FROM Point_Histories WHERE user_id = ?";
        String sql = "delete from Users where user_id=?";
        try (PreparedStatement psmt1 = connection.prepareStatement(sqlPoint)) {
            psmt1.setString(1, userId);
            psmt1.executeUpdate();

            try (PreparedStatement psmt = connection.prepareStatement(sql);
            ) {
                psmt.setString(1, userId);
                return psmt.executeUpdate();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

    }

    @Override
    public int update(User user) {
        //todo#3-5 회원수정, executeUpdate()을 반환합니다.
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "update Users set user_name=?, user_password=?, user_birth=? where user_id=?";

        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setString(1, user.getUserName());
            psmt.setString(2, user.getUserPassword());
            psmt.setString(3, user.getUserBirth());
            psmt.setString(4, user.getUserId());
            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

    }

    @Override
    public int updateLatestLoginAtByUserId(String userId, LocalDateTime latestLoginAt) {
        //todo#3-6, 마지막 로그인 시간 업데이트, executeUpdate()을 반환합니다.
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "update Users set latest_login_at=? where user_id=?";
        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setObject(1, latestLoginAt);
            psmt.setString(2, userId);

            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }

    }

    @Override
    public int updatePointByUserId(String userId, int point) {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        if (point < 0) {
            throw new IllegalArgumentException("적립 포인트가 음수입니다.");
        }
        String sql = "update Users set user_point= user_point + ? where user_id=?";
        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setObject(1, point);
            psmt.setString(2, userId);

            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int usePointByUserId(String userId, int point) {

        Connection connection = DataSourceUtils.getConnection(dataSource);
        if (point < 0) {
            throw new IllegalArgumentException("사용 포인트가 음수입니다.");
        }
        String sql = "update Users set user_point= user_point - ? where user_id=?";
        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setObject(1, point);
            psmt.setString(2, userId);

            return psmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }finally {
            DataSourceUtils.releaseConnection(connection,dataSource);
        }
    }

    @Override
    public int countByUserId(String userId) {
        //todo#3-7 userId와 일치하는 회원의 count를 반환합니다.
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select count(*) from Users where user_id=?";

        try (PreparedStatement psmt = connection.prepareStatement(sql);
        ) {
            psmt.setString(1, userId);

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

    @Override
    public int count() {
        Connection connection = DataSourceUtils.getConnection(dataSource);
        String sql = "select count(*) from Users";
        try (PreparedStatement psmt = connection.prepareStatement(sql)) {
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
