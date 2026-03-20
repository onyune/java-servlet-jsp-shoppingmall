package com.nhnacademy.shoppingmall.address.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.address.repository.AddressRepository;
import com.nhnacademy.shoppingmall.user.exception.UserNotFoundException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AddressServiceImplTest {

    @Mock
    AddressRepository addressRepository;

    @InjectMocks
    AddressServiceImpl addressService;

    static final String TEST_USER_ID = "testUser01";
    static final int TEST_ADDRESS_ID = 1;
    static final String TEST_ADDRESS = "광주광역시 동구 테스트로 123";
    static final String TEST_ADDRESS_UPDATED = "광주광역시 서구 수정로 456";

    private Address buildAddress() {
        return new Address(TEST_ADDRESS_ID, TEST_ADDRESS, TEST_USER_ID);
    }

    @Test
    void getAddressesByUserId_success() {
        List<Address> mockList = List.of(buildAddress());
        when(addressRepository.findByUserId(TEST_USER_ID)).thenReturn(mockList);

        List<Address> result = addressService.getAddressesByUserId(TEST_USER_ID);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getUserId()).isEqualTo(TEST_USER_ID);
        verify(addressRepository, times(1)).findByUserId(TEST_USER_ID);
    }

    @Test
    void getAddressesByUserId_nullUserId_throwsUserNotFoundException() {
        assertThatThrownBy(() -> addressService.getAddressesByUserId(null))
                .isInstanceOf(UserNotFoundException.class);

        verify(addressRepository, never()).findByUserId(any());
    }

    @Test
    void getAddressesByUserId_blankUserId_throwsUserNotFoundException() {
        assertThatThrownBy(() -> addressService.getAddressesByUserId("   "))
                .isInstanceOf(UserNotFoundException.class);

        verify(addressRepository, never()).findByUserId(any());
    }

    @Test
    void registerAddress_success() {
        Address address = buildAddress();
        when(addressRepository.save(address)).thenReturn(1);

        assertThatCode(() -> addressService.registerAddress(address))
                .doesNotThrowAnyException();

        verify(addressRepository, times(1)).save(address);
    }

    @Test
    void registerAddress_nullAddress_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> addressService.registerAddress(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("address는 null일 수 없습니다.");

        verify(addressRepository, never()).save(any());
    }

    @Test
    void registerAddress_nullUserId_throwsIllegalArgumentException() {
        Address address = new Address(0, TEST_ADDRESS, null);

        assertThatThrownBy(() -> addressService.registerAddress(address))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("userId는 null이거나 빈 값일 수 없습니다.");

        verify(addressRepository, never()).save(any());
    }

    @Test
    void registerAddress_blankUserId_throwsIllegalArgumentException() {
        Address address = new Address(0, TEST_ADDRESS, "  ");

        assertThatThrownBy(() -> addressService.registerAddress(address))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("userId는 null이거나 빈 값일 수 없습니다.");

        verify(addressRepository, never()).save(any());
    }

    @Test
    void registerAddress_nullAddressField_throwsIllegalArgumentException() {
        Address address = new Address(0, null, TEST_USER_ID);

        assertThatThrownBy(() -> addressService.registerAddress(address))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("주소는 null이거나 빈 값일 수 없습니다.");

        verify(addressRepository, never()).save(any());
    }

    @Test
    void registerAddress_blankAddressField_throwsIllegalArgumentException() {
        Address address = new Address(0, "  ", TEST_USER_ID);

        assertThatThrownBy(() -> addressService.registerAddress(address))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("주소는 null이거나 빈 값일 수 없습니다.");

        verify(addressRepository, never()).save(any());
    }

    @Test
    void getAddressById_success() {
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(1);
        when(addressRepository.findById(TEST_ADDRESS_ID)).thenReturn(Optional.of(buildAddress()));

        Optional<Address> result = addressService.getAddressById(TEST_ADDRESS_ID);

        assertThat(result).isPresent();
        assertThat(result.get().getAddressId()).isEqualTo(TEST_ADDRESS_ID);
        verify(addressRepository, times(1)).countById(TEST_ADDRESS_ID);
        verify(addressRepository, times(1)).findById(TEST_ADDRESS_ID);
    }

    @Test
    void getAddressById_notExists_throwsIllegalArgumentException() {
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(0);

        assertThatThrownBy(() -> addressService.getAddressById(TEST_ADDRESS_ID))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("존재하지 않는 주소입니다.");

        verify(addressRepository, never()).findById(anyInt());
    }

    @Test
    void modifyAddress_success() {
        Address address = new Address(TEST_ADDRESS_ID, TEST_ADDRESS_UPDATED, TEST_USER_ID);
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(1);
        when(addressRepository.update(address)).thenReturn(1);

        assertThatCode(() -> addressService.modifyAddress(address))
                .doesNotThrowAnyException();

        verify(addressRepository, times(1)).update(address);
    }

    @Test
    void modifyAddress_nullAddress_throwsIllegalArgumentException() {
        assertThatThrownBy(() -> addressService.modifyAddress(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("address는 null일 수 없습니다.");

        verify(addressRepository, never()).update(any());
    }

    @Test
    void modifyAddress_notExists_throwsIllegalArgumentException() {
        Address address = new Address(TEST_ADDRESS_ID, TEST_ADDRESS_UPDATED, TEST_USER_ID);
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(0);

        assertThatThrownBy(() -> addressService.modifyAddress(address))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("존재하지 않는 주소입니다.");

        verify(addressRepository, never()).update(any());
    }

    @Test
    void modifyAddress_blankAddressField_throwsIllegalArgumentException() {
        Address address = new Address(TEST_ADDRESS_ID, "  ", TEST_USER_ID);
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(1);

        assertThatThrownBy(() -> addressService.modifyAddress(address))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("주소는 null이거나 빈 값일 수 없습니다.");

        verify(addressRepository, never()).update(any());
    }

    @Test
    void removeAddress_success() {
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(1);
        when(addressRepository.deleteById(TEST_ADDRESS_ID)).thenReturn(1);

        assertThatCode(() -> addressService.removeAddress(TEST_ADDRESS_ID))
                .doesNotThrowAnyException();

        verify(addressRepository, times(1)).deleteById(TEST_ADDRESS_ID);
    }

    @Test
    void removeAddress_notExists_throwsIllegalArgumentException() {
        when(addressRepository.countById(TEST_ADDRESS_ID)).thenReturn(0);

        assertThatThrownBy(() -> addressService.removeAddress(TEST_ADDRESS_ID))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("존재하지 않는 주소입니다.");

        verify(addressRepository, never()).deleteById(anyInt());
    }
}