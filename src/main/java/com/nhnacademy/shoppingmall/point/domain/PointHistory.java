package com.nhnacademy.shoppingmall.point.domain;

import java.time.LocalDateTime;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
public class PointHistory {
    public enum PointType{
        EARN, //적립
        USE //사용
    }
    private int pointId;
    private int amount;
    private PointType pointType;
    private LocalDateTime createdAt;
    private String userId;
    private String comment;
    private Integer orderId; //orderId가 필요없는 경우도 있으니 nullable하게

    public PointHistory(int pointId, int amount, PointType pointType, LocalDateTime createdAt, String userId,
                        Integer orderId, String comment) {
        this.pointId = pointId;
        this.amount = amount;
        this.pointType = pointType;
        this.createdAt = createdAt;
        this.userId = userId;
        this.comment = comment;
        this.orderId = orderId;
    }

    public PointHistory(int amount, PointType pointType, LocalDateTime createdAt, String userId, Integer orderId, String comment) {
        this.amount = amount;
        this.pointType = pointType;
        this.createdAt = createdAt;
        this.userId = userId;
        this.orderId = orderId;
        this.comment = comment;
    }

}
