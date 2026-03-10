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
@AllArgsConstructor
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
    private LocalDateTime latestLoginAt;
}