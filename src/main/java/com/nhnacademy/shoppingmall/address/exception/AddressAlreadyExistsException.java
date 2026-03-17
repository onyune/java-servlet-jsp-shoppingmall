package com.nhnacademy.shoppingmall.address.exception;

import com.nhnacademy.shoppingmall.common.mvc.exception.BusinessException;

public class AddressAlreadyExistsException extends BusinessException {
    public AddressAlreadyExistsException(int addressId) {
        super(String.format("address already exist:%s",addressId));
    }
}
