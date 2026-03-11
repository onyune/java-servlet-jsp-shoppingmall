package com.nhnacademy.shoppingmall.user.exception;

public class AddressAlreadyExistsException extends RuntimeException {
    public AddressAlreadyExistsException(int addressId) {
        super(String.format("address already exist:%s",addressId));
    }
}
