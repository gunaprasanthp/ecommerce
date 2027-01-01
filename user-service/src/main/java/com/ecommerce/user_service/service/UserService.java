package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.APIResponse;
import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO);

    List<UserResponseDTO> getAllUser();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(@Valid UserRequestDTO userRequestDTO);

    UserResponseDTO fetchUserByEmail(String email);

    void deleteUser(Long id);
}
