
package com.ecommerce.user_service.repository;

import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import jakarta.persistence.EntityManager;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AddressRepositoryTest {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    // 1. Test saving address
    @Test
    void saveAddress_ShouldSaveAddressSuccessfully() {

        User user = createUser();

        userRepository.saveAndFlush(user);

        Address address = user.getAddress();

        assertNotNull(address.getAddressId());
        assertEquals("Anna Nagar", address.getStreet());
        assertEquals("Chennai", address.getCity());
    }

    // 2. Test finding address by ID
    @Test
    void findById_ShouldReturnAddress() {

        User user = createUser();

        userRepository.saveAndFlush(user);

        Long addressId = user.getAddress().getAddressId();

        Optional<Address> result =
                addressRepository.findById(addressId);

        assertTrue(result.isPresent());
        assertEquals("Anna Nagar", result.get().getStreet());
    }

    // 3. Test deleting address
    @Test
    void deleteAddress_ShouldDeleteAddressSuccessfully() {

        // Arrange
        User user = new User();
        user.setUsername("guna");
        user.setEmail("guna@gmail.com");
        user.setPassword("password123");
        user.setPhone("9876543210");

        User savedUser = userRepository.save(user);

        Address address = new Address();
        address.setStreet("Main Street");
        address.setCity("Chennai");
        address.setState("Tamil Nadu");
        address.setCountry("India");
        address.setPinCode("600001");

        address.setUser(savedUser);
        savedUser.setAddress(address);

        Address savedAddress = addressRepository.saveAndFlush(address);

        Long addressId = savedAddress.getAddressId();

        assertNotNull(addressId);

        // Act
        savedUser.setAddress(null);
        savedAddress.setUser(null);

        addressRepository.delete(savedAddress);
        addressRepository.flush();

        entityManager.clear();

        // Assert
        assertFalse(addressRepository.existsById(addressId));
    }

    // 4. Test address-user relationship
    @Test
    void findAddress_ShouldReturnAssociatedUser() {

        User user = createUser();

        userRepository.saveAndFlush(user);

        Long addressId = user.getAddress().getAddressId();

        Address result = addressRepository.findById(addressId)
                .orElseThrow();

        assertNotNull(result.getUser());
        assertEquals("guna", result.getUser().getUsername());
    }

    // Helper method
    private User createUser() {

        User user = new User();

        user.setUsername("guna");
        user.setEmail("guna@gmail.com");
        user.setPhone("9876543210");
        user.setPassword("password123");

        Address address = new Address();

        address.setStreet("Anna Nagar");
        address.setCity("Chennai");
        address.setState("Tamil Nadu");
        address.setCountry("India");
        address.setPinCode("600040");

        user.setAddress(address);
        address.setUser(user);

        return user;
    }
}
