package com.nhnacademy.shoppingmall.user.repository;

import com.nhnacademy.shoppingmall.user.domain.Address;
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
