package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.UserNotFoundException;
import com.ecommerce.user_service.mapper.AddressMapper;
import com.ecommerce.user_service.repository.AddressRepository;
import com.ecommerce.user_service.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AddressServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AddressRepository addressRepository;

    @Mock
    private AddressMapper addressMapper;

    @InjectMocks
    private AddressServiceImpl addressService;

    private User user;
    private Address address;
    private AddressDTO addressDTO;

    @BeforeEach
    void setUp() {

        user = new User();
        user.setId(1L);
        user.setUsername("guna");
        user.setEmail("guna@gmail.com");

        address = new Address();
        address.setAddressId(1L);
        address.setStreet("Anna Nagar");
        address.setCity("Chennai");
        address.setState("Tamil Nadu");
        address.setCountry("India");
        address.setPinCode("600040");

        addressDTO = new AddressDTO();
        addressDTO.setAddressId(1L);
        addressDTO.setStreet("Anna Nagar");
        addressDTO.setCity("Chennai");
        addressDTO.setState("Tamil Nadu");
        addressDTO.setCountry("India");
        addressDTO.setPinCode("600040");
    }

    // 1. ADD ADDRESS - SUCCESS
    @Test
    void addAddress_ShouldSaveAddressSuccessfully() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(addressMapper.toEntity(addressDTO))
                .thenReturn(address);

        when(userRepository.save(user))
                .thenReturn(user);

        when(addressMapper.toDTO(address))
                .thenReturn(addressDTO);

        AddressDTO result =
                addressService.addAddress(1L, addressDTO);

        assertNotNull(result);
        assertEquals("Anna Nagar", result.getStreet());
        assertEquals("Chennai", result.getCity());

        assertSame(address, user.getAddress());
        assertSame(user, address.getUser());

        verify(userRepository).findById(1L);
        verify(addressMapper).toEntity(addressDTO);
        verify(userRepository).save(user);
        verify(addressMapper).toDTO(address);
    }

    // 2. ADD ADDRESS - USER NOT FOUND
    @Test
    void addAddress_ShouldThrowException_WhenUserNotFound() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> addressService.addAddress(1L, addressDTO)
        );

        verify(userRepository).findById(1L);
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(addressMapper);
    }

    // 3. ADD ADDRESS - ADDRESS ALREADY EXISTS
    @Test
    void addAddress_ShouldThrowException_WhenAddressAlreadyExists() {

        user.setAddress(address);

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        assertThrows(
                IllegalStateException.class,
                () -> addressService.addAddress(1L, addressDTO)
        );

        verify(userRepository).findById(1L);
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(addressMapper);
    }

    // 4. GET ADDRESS BY USER ID - SUCCESS
    @Test
    void getAddressByUserId_ShouldReturnAddress() {

        user.setAddress(address);

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(addressMapper.toDTO(address))
                .thenReturn(addressDTO);

        AddressDTO result =
                addressService.getAddressByUserId(1L);

        assertNotNull(result);
        assertEquals("Anna Nagar", result.getStreet());
        assertEquals("Chennai", result.getCity());

        verify(userRepository).findById(1L);
        verify(addressMapper).toDTO(address);
    }

    // 5. GET ADDRESS - USER NOT FOUND
    @Test
    void getAddressByUserId_ShouldThrowException_WhenUserNotFound() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> addressService.getAddressByUserId(1L)
        );

        verify(userRepository).findById(1L);
        verifyNoInteractions(addressMapper);
    }

    // 6. GET ADDRESS - ADDRESS NOT FOUND
    @Test
    void getAddressByUserId_ShouldThrowException_WhenAddressNotFound() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        assertThrows(
                UserNotFoundException.class,
                () -> addressService.getAddressByUserId(1L)
        );

        verify(userRepository).findById(1L);
        verifyNoInteractions(addressMapper);
    }

    // 7. UPDATE ADDRESS - SUCCESS
    @Test
    void updateAddress_ShouldUpdateAddressSuccessfully() {

        AddressDTO updatedDTO = new AddressDTO();
        updatedDTO.setStreet("T Nagar");
        updatedDTO.setCity("Chennai");
        updatedDTO.setState("Tamil Nadu");
        updatedDTO.setCountry("India");
        updatedDTO.setPinCode("600017");

        when(addressRepository.findById(1L))
                .thenReturn(Optional.of(address));

        when(addressRepository.save(address))
                .thenReturn(address);

        when(addressMapper.toDTO(address))
                .thenReturn(updatedDTO);

        AddressDTO result =
                addressService.updateAddress(1L, updatedDTO);

        assertNotNull(result);
        assertEquals("T Nagar", result.getStreet());
        assertEquals("600017", result.getPinCode());

        assertEquals("T Nagar", address.getStreet());
        assertEquals("600017", address.getPinCode());

        verify(addressRepository).findById(1L);
        verify(addressRepository).save(address);
        verify(addressMapper).toDTO(address);
    }

    // 8. UPDATE ADDRESS - ADDRESS NOT FOUND
    @Test
    void updateAddress_ShouldThrowException_WhenAddressNotFound() {

        when(addressRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> addressService.updateAddress(1L, addressDTO)
        );

        verify(addressRepository).findById(1L);
        verify(addressRepository, never()).save(any(Address.class));
        verifyNoInteractions(addressMapper);
    }

    // 9. DELETE ADDRESS - SUCCESS
    @Test
    void deleteAddress_ShouldDeleteAddressSuccessfully() {

        address.setUser(user);
        user.setAddress(address);

        when(addressRepository.findById(1L))
                .thenReturn(Optional.of(address));

        addressService.deleteAddress(1L);

        assertNull(user.getAddress());

        verify(addressRepository).findById(1L);
        verify(addressRepository).delete(address);
    }

    // 10. DELETE ADDRESS - ADDRESS NOT FOUND
    @Test
    void deleteAddress_ShouldThrowException_WhenAddressNotFound() {

        when(addressRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> addressService.deleteAddress(1L)
        );

        verify(addressRepository).findById(1L);
        verify(addressRepository, never()).delete(any(Address.class));
    }
}
