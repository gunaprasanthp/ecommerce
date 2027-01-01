package com.ecommerce.user_service.dto;

import com.ecommerce.user_service.entity.Address;
import lombok.Data;

@Data
public class UserResponseDTO {

    private String username;

    private String email;

    private String phone;

    private AddressDTO addressDTO;
}
