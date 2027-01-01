package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;

public interface UserService {

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO);
}
