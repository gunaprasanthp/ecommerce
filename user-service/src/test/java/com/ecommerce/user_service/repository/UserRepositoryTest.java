
package com.ecommerce.user_service.repository;

import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    // 1. Test saving a user
    @Test
    void saveUser_ShouldSaveUserSuccessfully() {

        User user = createUser();

        User savedUser = userRepository.save(user);

        assertNotNull(savedUser.getId());
        assertEquals("guna", savedUser.getUsername());
        assertEquals("guna@gmail.com", savedUser.getEmail());
    }

    // 2. Test finding user by ID
    @Test
    void findById_ShouldReturnUser() {

        User user = userRepository.save(createUser());

        Optional<User> result =
                userRepository.findById(user.getId());

        assertTrue(result.isPresent());
        assertEquals("guna", result.get().getUsername());
    }

    // 3. Test finding user by email
    @Test
    void findByEmail_ShouldReturnUser() {

        User user = userRepository.save(createUser());

        Optional<User> result =
                userRepository.findByEmail("guna@gmail.com");

        assertTrue(result.isPresent());
        assertEquals("guna", result.get().getUsername());
    }

    // 4. Test deleting user
    @Test
    void deleteUser_ShouldDeleteUserSuccessfully() {

        User user = userRepository.save(createUser());

        Long userId = user.getId();

        userRepository.deleteById(userId);
        userRepository.flush();

        Optional<User> result =
                userRepository.findById(userId);

        assertFalse(result.isPresent());
    }

    // 5. Test cascade saving of address
    @Test
    void saveUser_ShouldSaveAssociatedAddress() {

        User user = createUser();

        User savedUser = userRepository.saveAndFlush(user);

        assertNotNull(savedUser.getAddress());
        assertNotNull(savedUser.getAddress().getAddressId());

        assertEquals(
                savedUser.getId(),
                savedUser.getAddress().getUser().getId()
        );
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

        // Establish bidirectional relationship
        user.setAddress(address);
        address.setUser(user);

        return user;
    }
}
