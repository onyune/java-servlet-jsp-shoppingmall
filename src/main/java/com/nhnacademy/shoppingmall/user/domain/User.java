package com.nhnacademy.shoppingmall.user.domain;

import java.time.LocalDateTime;
import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@EqualsAndHashCode
@ToString
public class User {
    public enum Auth{
        ROLE_ADMIN,ROLE_USER
    }
    private String userId;
    @Setter
    private String userName;
    @Setter
    private String userPassword;
    @Setter
    private String userBirth;
    @Setter
    private Auth userAuth;
    @Setter
    private int userPoint;
    private LocalDateTime createdAt;
    @Setter
    private LocalDateTime latestLoginAt;

    public User(String userId, String userName, String userPassword, String userBirth) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userBirth = userBirth;
        this.userAuth=Auth.ROLE_USER;
        this.userPoint=1000000;
        this.createdAt=LocalDateTime.now();
    }

    public User(String userId, String userName, String userPassword, String userBirth, Auth userAuth, int userPoint,
                LocalDateTime createdAt, LocalDateTime latestLoginAt) {
        this.userId = userId;
        this.userName = userName;
        this.userPassword = userPassword;
        this.userBirth = userBirth;
        this.userAuth = userAuth;
        this.userPoint = userPoint;
        this.createdAt = createdAt;
        this.latestLoginAt = latestLoginAt;
    }
}