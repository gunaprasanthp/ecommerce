package com.ecommerce.user_service.service;

import com.ecommerce.user_service.dto.AddressDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;


public interface AddressService {
    AddressDTO addAddress(Long userId, @Valid AddressDTO addressDTO);

    AddressDTO getAddressByUserId(Long userId);

    AddressDTO updateAddress(Long addressId, @Valid AddressDTO addressDTO);

    void deleteAddress(Long addressId);
}
