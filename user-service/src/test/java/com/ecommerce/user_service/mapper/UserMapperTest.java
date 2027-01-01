
package com.ecommerce.user_service.mapper;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    private UserMapper userMapper;
    private AddressMapper addressMapper;

    @BeforeEach
    void setUp() {
        addressMapper = new AddressMapper();
        userMapper = new UserMapper(addressMapper);
    }

    // Test user entity to response DTO
    @Test
    void toResponseDTO_ShouldConvertUserToResponseDTO() {

        Address address = new Address();
        address.setAddressId(1L);
        address.setStreet("Anna Nagar");
        address.setCity("Chennai");
        address.setState("Tamil Nadu");
        address.setCountry("India");
        address.setPinCode("600040");

        User user = new User();
        user.setUsername("guna");
        user.setEmail("guna@gmail.com");
        user.setPhone("9876543210");
        user.setPassword("password123");
        user.setAddress(address);

        address.setUser(user);

        UserResponseDTO result = userMapper.toResponseDTO(user);

        assertNotNull(result);
        assertEquals("guna", result.getUsername());
        assertEquals("guna@gmail.com", result.getEmail());
        assertEquals("9876543210", result.getPhone());

        assertNotNull(result.getAddressDTO());
        assertEquals("Anna Nagar", result.getAddressDTO().getStreet());
        assertEquals("Chennai", result.getAddressDTO().getCity());

        // Password must not be exposed
        assertFalse(result.toString().contains("password123"));
    }

    // Test user request DTO to entity
    @Test
    void toEntity_ShouldConvertUserRequestDTOToEntity() {

        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setStreet("Anna Nagar");
        addressDTO.setCity("Chennai");
        addressDTO.setState("Tamil Nadu");
        addressDTO.setCountry("India");
        addressDTO.setPinCode("600040");

        UserRequestDTO requestDTO = new UserRequestDTO();
        requestDTO.setUsername("guna");
        requestDTO.setEmail("guna@gmail.com");
        requestDTO.setPhone("9876543210");
        requestDTO.setPassword("password123");
        requestDTO.setAddressDTO(addressDTO);

        User result = userMapper.toEntity(requestDTO);

        assertNotNull(result);
        assertEquals("guna", result.getUsername());
        assertEquals("guna@gmail.com", result.getEmail());
        assertEquals("9876543210", result.getPhone());
        assertEquals("password123", result.getPassword());

        assertNotNull(result.getAddress());
        assertEquals("Anna Nagar", result.getAddress().getStreet());

        // Verify bidirectional relationship
        assertSame(result, result.getAddress().getUser());
    }
}
