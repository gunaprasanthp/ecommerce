
package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.UserNotFoundException;
import com.ecommerce.user_service.mapper.AddressMapper;
import com.ecommerce.user_service.mapper.UserMapper;
import com.ecommerce.user_service.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private AddressMapper addressMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private Address address;
    private UserRequestDTO userRequestDTO;
    private UserResponseDTO userResponseDTO;
    private AddressDTO addressDTO;

    @BeforeEach
    void setUp() {

        user = new User();
        user.setId(1L);
        user.setUsername("guna");
        user.setEmail("guna@gmail.com");
        user.setPhone("9876543210");
        user.setPassword("password123");

        address = new Address();
        address.setAddressId(1L);
        address.setStreet("Anna Nagar");
        address.setCity("Chennai");
        address.setState("Tamil Nadu");
        address.setCountry("India");
        address.setPinCode("600040");

        user.setAddress(address);
        address.setUser(user);

        addressDTO = new AddressDTO();
        addressDTO.setAddressId(1L);
        addressDTO.setStreet("Anna Nagar");
        addressDTO.setCity("Chennai");
        addressDTO.setState("Tamil Nadu");
        addressDTO.setCountry("India");
        addressDTO.setPinCode("600040");

        userRequestDTO = new UserRequestDTO();
        userRequestDTO.setUsername("guna");
        userRequestDTO.setEmail("guna@gmail.com");
        userRequestDTO.setPhone("9876543210");
        userRequestDTO.setPassword("password123");
        userRequestDTO.setAddressDTO(addressDTO);

        userResponseDTO = new UserResponseDTO();
        userResponseDTO.setUsername("guna");
        userResponseDTO.setEmail("guna@gmail.com");
        userResponseDTO.setPhone("9876543210");
        userResponseDTO.setAddressDTO(addressDTO);
    }

    // 1. CREATE USER - SUCCESS
    @Test
    void createUser_ShouldCreateUserSuccessfully() {

        when(userMapper.toEntity(userRequestDTO))
                .thenReturn(user);

        when(userRepository.save(user))
                .thenReturn(user);

        when(userMapper.toResponseDTO(user))
                .thenReturn(userResponseDTO);

        UserResponseDTO result =
                userService.createUser(userRequestDTO);

        assertNotNull(result);
        assertEquals("guna", result.getUsername());
        assertEquals("guna@gmail.com", result.getEmail());

        verify(userMapper).toEntity(userRequestDTO);
        verify(userRepository).save(user);
        verify(userMapper).toResponseDTO(user);
    }

    // 2. GET ALL USERS - SUCCESS
    @Test
    void getAllUser_ShouldReturnAllUsers() {

        User user2 = new User();
        user2.setId(2L);
        user2.setUsername("kamal");
        user2.setEmail("kamal@gmail.com");

        UserResponseDTO response2 = new UserResponseDTO();
        response2.setUsername("kamal");
        response2.setEmail("kamal@gmail.com");

        when(userRepository.findAll())
                .thenReturn(List.of(user, user2));

        when(userMapper.toResponseDTO(user))
                .thenReturn(userResponseDTO);

        when(userMapper.toResponseDTO(user2))
                .thenReturn(response2);

        List<UserResponseDTO> result =
                userService.getAllUser();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("guna", result.get(0).getUsername());
        assertEquals("kamal", result.get(1).getUsername());

        verify(userRepository).findAll();
        verify(userMapper, times(2)).toResponseDTO(any(User.class));
    }

    // 3. GET ALL USERS - EMPTY LIST
    @Test
    void getAllUser_ShouldReturnEmptyList_WhenNoUsersExist() {

        when(userRepository.findAll())
                .thenReturn(List.of());

        List<UserResponseDTO> result =
                userService.getAllUser();

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(userRepository).findAll();
        verifyNoInteractions(userMapper);
    }

    // 4. GET USER BY ID - SUCCESS
    @Test
    void getUserById_ShouldReturnUser() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        when(userMapper.toResponseDTO(user))
                .thenReturn(userResponseDTO);

        UserResponseDTO result =
                userService.getUserById(1L);

        assertNotNull(result);
        assertEquals("guna", result.getUsername());
        assertEquals("guna@gmail.com", result.getEmail());

        verify(userRepository).findById(1L);
        verify(userMapper).toResponseDTO(user);
    }

    // 5. GET USER BY ID - USER NOT FOUND
    @Test
    void getUserById_ShouldThrowException_WhenUserNotFound() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> userService.getUserById(1L)
        );

        verify(userRepository).findById(1L);
        verifyNoInteractions(userMapper);
    }

    // 6. UPDATE USER - SUCCESS WITH EXISTING ADDRESS
    @Test
    void updateUser_ShouldUpdateUserSuccessfully() {

        UserRequestDTO updatedDTO = new UserRequestDTO();
        updatedDTO.setUsername("guna_updated");
        updatedDTO.setEmail("guna@gmail.com");
        updatedDTO.setPhone("9999999999");
        updatedDTO.setPassword("newpassword123");

        AddressDTO updatedAddressDTO = new AddressDTO();
        updatedAddressDTO.setStreet("T Nagar");
        updatedAddressDTO.setCity("Chennai");
        updatedAddressDTO.setState("Tamil Nadu");
        updatedAddressDTO.setCountry("India");
        updatedAddressDTO.setPinCode("600017");

        updatedDTO.setAddressDTO(updatedAddressDTO);

        when(userRepository.findByEmail("guna@gmail.com"))
                .thenReturn(Optional.of(user));

        when(userRepository.save(user))
                .thenReturn(user);

        when(userMapper.toResponseDTO(user))
                .thenReturn(userResponseDTO);

        UserResponseDTO result =
                userService.updateUser(updatedDTO);

        assertNotNull(result);

        assertEquals("guna_updated", user.getUsername());
        assertEquals("9999999999", user.getPhone());
        assertEquals("newpassword123", user.getPassword());

        assertEquals("T Nagar", user.getAddress().getStreet());
        assertEquals("600017", user.getAddress().getPinCode());

        verify(userRepository).findByEmail("guna@gmail.com");
        verify(userRepository).save(user);
        verify(userMapper).toResponseDTO(user);

        verifyNoInteractions(addressMapper);
    }

    // 7. UPDATE USER - USER NOT FOUND
    @Test
    void updateUser_ShouldThrowException_WhenUserNotFound() {

        when(userRepository.findByEmail("guna@gmail.com"))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> userService.updateUser(userRequestDTO)
        );

        verify(userRepository).findByEmail("guna@gmail.com");
        verify(userRepository, never()).save(any(User.class));
        verifyNoInteractions(userMapper, addressMapper);
    }

    // 8. UPDATE USER - ADD ADDRESS WHEN ADDRESS DOES NOT EXIST
    @Test
    void updateUser_ShouldAddAddress_WhenAddressDoesNotExist() {

        user.setAddress(null);

        when(userRepository.findByEmail("guna@gmail.com"))
                .thenReturn(Optional.of(user));

        when(addressMapper.toEntity(addressDTO))
                .thenReturn(address);

        when(userRepository.save(user))
                .thenReturn(user);

        when(userMapper.toResponseDTO(user))
                .thenReturn(userResponseDTO);

        UserResponseDTO result =
                userService.updateUser(userRequestDTO);

        assertNotNull(result);
        assertNotNull(user.getAddress());

        assertSame(user, user.getAddress().getUser());
        assertEquals("Anna Nagar", user.getAddress().getStreet());

        verify(addressMapper).toEntity(addressDTO);
        verify(userRepository).save(user);
        verify(userMapper).toResponseDTO(user);
    }

    // 9. FETCH USER BY EMAIL - SUCCESS
    @Test
    void fetchUserByEmail_ShouldReturnUser() {

        when(userRepository.findByEmail("guna@gmail.com"))
                .thenReturn(Optional.of(user));

        when(userMapper.toResponseDTO(user))
                .thenReturn(userResponseDTO);

        UserResponseDTO result =
                userService.fetchUserByEmail("guna@gmail.com");

        assertNotNull(result);
        assertEquals("guna", result.getUsername());
        assertEquals("guna@gmail.com", result.getEmail());

        verify(userRepository).findByEmail("guna@gmail.com");
        verify(userMapper).toResponseDTO(user);
    }

    // 10. FETCH USER BY EMAIL - USER NOT FOUND
    @Test
    void fetchUserByEmail_ShouldThrowException_WhenUserNotFound() {

        when(userRepository.findByEmail("guna@gmail.com"))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> userService.fetchUserByEmail("guna@gmail.com")
        );

        verify(userRepository).findByEmail("guna@gmail.com");
        verifyNoInteractions(userMapper);
    }

    // 11. DELETE USER - SUCCESS
    @Test
    void deleteUser_ShouldDeleteUserSuccessfully() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.of(user));

        userService.deleteUser(1L);

        verify(userRepository).findById(1L);
        verify(userRepository).delete(user);
    }

    // 12. DELETE USER - USER NOT FOUND
    @Test
    void deleteUser_ShouldThrowException_WhenUserNotFound() {

        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                UserNotFoundException.class,
                () -> userService.deleteUser(1L)
        );

        verify(userRepository).findById(1L);
        verify(userRepository, never()).delete(any(User.class));
    }
}
