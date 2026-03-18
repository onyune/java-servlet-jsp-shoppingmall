package com.nhnacademy.shoppingmall.address.service.impl;

import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.address.repository.AddressRepository;
import com.nhnacademy.shoppingmall.address.service.AddressService;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
    private final AddressRepository addressRepository;

    @Transactional(readOnly = true)
    @Override
    public List<Address> getAddressesByUserId(String userId) {
        if(userId==null || userId.isBlank()){
            throw new UserNotFoundException(userId);
        }
        return addressRepository.findByUserId(userId);
    }

    @Override
    public void registerAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("address는 null일 수 없습니다.");
        }
        if (address.getUserId() == null || address.getUserId().isBlank()) {
            throw new IllegalArgumentException("userId는 null이거나 빈 값일 수 없습니다.");
        }
        if (address.getAddress() == null || address.getAddress().isBlank()) {
            throw new IllegalArgumentException("주소는 null이거나 빈 값일 수 없습니다.");
        }
        addressRepository.save(address);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Address> getAddressById(int addressId) {
        if (addressRepository.countById(addressId)==0) {
            throw new IllegalArgumentException("존재하지 않는 주소입니다. addressId: "+addressId);
        }
        return addressRepository.findById(addressId);
    }

    @Override
    public void modifyAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("address는 null일 수 없습니다.");
        }
        if (addressRepository.countById(address.getAddressId())==0) {
            throw new IllegalArgumentException("존재하지 않는 주소입니다. addressId: "+address.getAddressId());
        }
        if (address.getAddress() == null || address.getAddress().isBlank()) {
            throw new IllegalArgumentException("주소는 null이거나 빈 값일 수 없습니다.");
        }
        addressRepository.update(address);
    }

    @Override
    public void removeAddress(int addressId) {
        if (addressRepository.countById(addressId)==0) {
            throw new IllegalArgumentException("존재하지 않는 주소입니다. addressId: "+addressId);
        }
        addressRepository.deleteById(addressId);
    }


}
