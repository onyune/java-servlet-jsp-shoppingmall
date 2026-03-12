package com.nhnacademy.shoppingmall.address.domain;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
@AllArgsConstructor
public class Address {
    private int addressId;
    @Setter
    private String address;
    @Setter
    private String userId;

    public Address(String address, String userId) {
        this.address = address;
        this.userId = userId;
    }
}
