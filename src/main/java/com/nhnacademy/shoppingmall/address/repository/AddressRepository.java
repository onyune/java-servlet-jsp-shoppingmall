package com.nhnacademy.shoppingmall.address.repository;

import com.nhnacademy.shoppingmall.address.domain.Address;
import java.util.List;
import java.util.Optional;

public interface AddressRepository {
    List<Address> findByUserId(String userId);
    Optional<Address> findById (int addressId);
    int save(Address address);
    int update(Address address);
    int deleteById(int addressId);
    int countById(int addressId);

}
