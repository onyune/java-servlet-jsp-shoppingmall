package com.nhnacademy.shoppingmall.address.service;

import com.nhnacademy.shoppingmall.address.domain.Address;
import java.util.List;
import java.util.Optional;

public interface AddressService {
    List<Address> getAddressesByUserId(String userId);
    void registerAddress(Address address);
    void modifyAddress(Address address);
    void removeAddress(int addressId);
    Optional<Address> getAddressById(int addressId);
}
