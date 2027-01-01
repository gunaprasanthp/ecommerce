package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.APIResponse;
import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.UserNotFoundException;
import com.ecommerce.user_service.mapper.AddressMapper;
import com.ecommerce.user_service.mapper.UserMapper;
import com.ecommerce.user_service.repository.UserRepository;
import com.ecommerce.user_service.service.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AddressMapper addressMapper;



    UserResponseDTO getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("User not found")
        );

        return userMapper.toResponseDTO(user);
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        User user = userMapper.toEntity(userRequestDTO);
        User savedUser = userRepository.save(user);
        UserResponseDTO userResponseDTO = userMapper.toResponseDTO(savedUser);
        return userResponseDTO;
    }

    @Override
    public List<UserResponseDTO> getAllUser() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponseDTO)
                .toList();
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        return getUser(id);
    }

    @Override
    @Transactional
    public UserResponseDTO updateUser(UserRequestDTO userRequestDTO) {

    // Find existing user by email
    User existingUser =
        userRepository
            .findByEmail(userRequestDTO.getEmail())
            .orElseThrow(
                () -> new UserNotFoundException("user not found"));

        // Update user details
        existingUser.setUsername(userRequestDTO.getUsername());
        existingUser.setPhone(userRequestDTO.getPhone());

        // Update password only after encoding it
        existingUser.setPassword(userRequestDTO.getPassword());

        // Update address
        Address address = existingUser.getAddress();

        if (address == null) {
            address = addressMapper.toEntity(userRequestDTO.getAddressDTO());

            address.setUser(existingUser);
            existingUser.setAddress(address);

        } else {
            AddressDTO addressDTO = userRequestDTO.getAddressDTO();

            address.setStreet(addressDTO.getStreet());
            address.setCity(addressDTO.getCity());
            address.setState(addressDTO.getState());
            address.setCountry(addressDTO.getCountry());
            address.setPinCode(addressDTO.getPinCode());
        }

        User updatedUser = userRepository.save(existingUser);

        return userMapper.toResponseDTO(updatedUser);
    }

    @Override
    public UserResponseDTO fetchUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UserNotFoundException("user not found"));

        return userMapper.toResponseDTO(user);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("user not found"));

        userRepository.delete(user);
    }


}
