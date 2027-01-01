package com.ecommerce.user_service.mapper;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.entity.Address;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressMapperTest {

    private AddressMapper addressMapper;

    @BeforeEach
    void setUp() {
        addressMapper = new AddressMapper();
    }

    // Test entity to DTO conversion
    @Test
    void toDTO_ShouldConvertAddressToDTO() {

        Address address = new Address();
        address.setAddressId(1L);
        address.setStreet("Anna Nagar");
        address.setCity("Chennai");
        address.setState("Tamil Nadu");
        address.setCountry("India");
        address.setPinCode("600040");

        AddressDTO result = addressMapper.toDTO(address);

        assertNotNull(result);
        assertEquals(1L, result.getAddressId());
        assertEquals("Anna Nagar", result.getStreet());
        assertEquals("Chennai", result.getCity());
        assertEquals("Tamil Nadu", result.getState());
        assertEquals("India", result.getCountry());
        assertEquals("600040", result.getPinCode());
    }

    // Test DTO to entity conversion
    @Test
    void toEntity_ShouldConvertDTOToAddress() {

        AddressDTO dto = new AddressDTO();
        dto.setAddressId(1L);
        dto.setStreet("Anna Nagar");
        dto.setCity("Chennai");
        dto.setState("Tamil Nadu");
        dto.setCountry("India");
        dto.setPinCode("600040");

        Address result = addressMapper.toEntity(dto);

        assertNotNull(result);

        // Mapper should not copy the ID during creation
        assertNull(result.getAddressId());

        assertEquals("Anna Nagar", result.getStreet());
        assertEquals("Chennai", result.getCity());
        assertEquals("Tamil Nadu", result.getState());
        assertEquals("India", result.getCountry());
        assertEquals("600040", result.getPinCode());
    }

    // Test null input
    @Test
    void toDTO_ShouldReturnNull_WhenAddressIsNull() {

        AddressDTO result = addressMapper.toDTO(null);

        assertNull(result);
    }

    @Test
    void toEntity_ShouldReturnNull_WhenDTOIsNull() {

        Address result = addressMapper.toEntity(null);

        assertNull(result);
    }
}
