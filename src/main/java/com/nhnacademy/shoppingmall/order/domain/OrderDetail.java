package com.nhnacademy.shoppingmall.order.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class OrderDetail {
    private int orderDetailId;
    private int quantity;
    private int unitPrice;
    private int itemTotalAmount;
    private int orderId;
    private int productsId;
}
