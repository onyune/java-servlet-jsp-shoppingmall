package com.nhnacademy.shoppingmall.address.repository.impl;

import static org.assertj.core.api.Assertions.assertThat;

import com.nhnacademy.shoppingmall.address.domain.Address;
import com.nhnacademy.shoppingmall.common.mvc.transaction.DbConnectionThreadLocal;
import com.nhnacademy.shoppingmall.user.domain.User;
import com.nhnacademy.shoppingmall.user.repository.impl.UserRepositoryImpl;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AddressRepositoryImplTest {

    static final String TEST_USER_ID = "testUser01";
    static final String TEST_ADDRESS = "광주광역시 동구 테스트로 123";
    static final String TEST_ADDRESS_UPDATED = "광주광역시 서구 수정로 456";

    AddressRepositoryImpl addressRepository;
    UserRepositoryImpl userRepository;

    @BeforeEach
    void setUp() {
        DbConnectionThreadLocal.initialize(false);
        addressRepository = new AddressRepositoryImpl();
        userRepository = new UserRepositoryImpl();

        User testUser = new User(
                TEST_USER_ID,
                "주소테스트유저",
                "password123",
                "19900101",
                User.Auth.ROLE_USER,
                0,
                LocalDateTime.now(),
                null
        );
        userRepository.save(testUser);
    }

    @AfterEach
    void tearDown() {
        DbConnectionThreadLocal.setSqlError(true);
        DbConnectionThreadLocal.reset();
    }

    private int saveTestAddress() {
        addressRepository.save(new Address(0, TEST_ADDRESS, TEST_USER_ID));
        return addressRepository.findByUserId(TEST_USER_ID)
                .stream()
                .filter(a -> a.getAddress().equals(TEST_ADDRESS))
                .findFirst()
                .orElseThrow()
                .getAddressId();
    }

    @Test
    @Order(1)
    void save() {
        Address address = new Address(0, TEST_ADDRESS, TEST_USER_ID);
        int result = addressRepository.save(address);
        assertThat(result).isEqualTo(1);
    }

    @Test
    @Order(2)
    void findByUser_Id_success() {
        addressRepository.save(new Address(0, TEST_ADDRESS, TEST_USER_ID));

        List<Address> result = addressRepository.findByUserId(TEST_USER_ID);

        assertThat(result).isNotNull();
        assertThat(result).isNotEmpty();
        assertThat(result).anyMatch(a -> a.getAddress().equals(TEST_ADDRESS));
        assertThat(result).allMatch(a -> a.getUserId().equals(TEST_USER_ID));
    }

    @Test
    @Order(3)
    void findByUserId_nonExistentUser_returnsEmptyList() {
        List<Address> result = addressRepository.findByUserId("nonExistentUser_xyz");

        assertThat(result).isNotNull();
        assertThat(result).isEmpty();
    }

    @Test
    @Order(4)
    void findById_success() {
        int addressId = saveTestAddress();
        Optional<Address> result = addressRepository.findById(addressId);

        assertThat(result).isPresent();
        assertThat(result.get().getAddressId()).isEqualTo(addressId);
        assertThat(result.get().getAddress()).isEqualTo(TEST_ADDRESS);
        assertThat(result.get().getUserId()).isEqualTo(TEST_USER_ID);
    }

    @Test
    @Order(5)
    void findById_notFound_returnsEmpty() {
        Optional<Address> result = addressRepository.findById(-999);
        assertThat(result).isEmpty();
    }

    @Test
    @Order(6)
    void update_success(){
        int addressId = saveTestAddress();
        Address updateAddress = new Address(addressId, TEST_ADDRESS_UPDATED, TEST_USER_ID);
        int result = addressRepository.update(updateAddress);

        assertThat(result).isEqualTo(1);
        Optional<Address> found = addressRepository.findById(addressId);
        assertThat(found).isPresent();
        assertThat(found.get().getAddress()).isEqualTo(TEST_ADDRESS_UPDATED);
    }

    @Test
    @Order(7)
    void deleteById_success(){
        int addressId = saveTestAddress();

        int result = addressRepository.deleteById(addressId);

        assertThat(result).isEqualTo(1);
        assertThat(addressRepository.findById(addressId)).isEmpty();
    }
    @Test
    @Order(8)
    void countById_exists_returnsOne() {
        int addressId = saveTestAddress();

        int count = addressRepository.countById(addressId);

        assertThat(count).isEqualTo(1);
    }

    @Test
    @Order(9)
    void countById_notExists_returnsZero() {
        int count = addressRepository.countById(-999);

        assertThat(count).isEqualTo(0);
    }

    @Test
    @Order(10)
    void save_multipleAddresses_sameUser() {
        addressRepository.save(new Address(0, TEST_ADDRESS, TEST_USER_ID));
        addressRepository.save(new Address(0, TEST_ADDRESS_UPDATED, TEST_USER_ID));

        List<Address> result = addressRepository.findByUserId(TEST_USER_ID);

        assertThat(result.size()).isGreaterThanOrEqualTo(2);
    }
}
