package com.ecommerce.user_service.mapper;

import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserMapper {

    private final AddressMapper addressMapper;

    public UserRequestDTO toRequestDTO(User user) {

        UserRequestDTO dto = new UserRequestDTO();

        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setPhone(user.getPhone());
        dto.setAddressDTO(addressMapper.toDTO(user.getAddress()));

        return dto;
    }

    public UserResponseDTO toResponseDTO(User user) {

        UserResponseDTO dto = new UserResponseDTO();

        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setAddressDTO(addressMapper.toDTO(user.getAddress()));

        return dto;
    }

    public User toEntity(UserRequestDTO dto) {

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhone(dto.getPhone());

        Address address = addressMapper.toEntity(dto.getAddressDTO());

        // Set both sides of the relationship
        user.setAddress(address);
        address.setUser(user);

        return user;
    }
}