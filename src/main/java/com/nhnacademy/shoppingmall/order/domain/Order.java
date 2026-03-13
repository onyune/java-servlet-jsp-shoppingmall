package com.nhnacademy.shoppingmall.order.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private int orderId;
    private LocalDateTime orderDate;
    private int totalAmount;
    private int usedPoint;
    private int savedPoint;
    private String status;
    private String userId;

    public String getFormattedOrderDate() {
        if (this.orderDate == null) {
            return "-";
        }
        return this.orderDate.toString().replace("T", " ");
    }

}
