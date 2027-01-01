package com.ecommerce.user_service.mapper;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.entity.Address;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

    public AddressDTO toDTO(Address address) {

        if (address == null) {
            return null;
        }

        AddressDTO dto = new AddressDTO();

        dto.setAddressId(address.getAddressId());
        dto.setStreet(address.getStreet());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setCountry(address.getCountry());
        dto.setPinCode(address.getPinCode());

        return dto;
    }

    public Address toEntity(AddressDTO dto) {

        if (dto == null) {
            return null;
        }

        Address address = new Address();

        // Do not set addressId during user creation.
        address.setStreet(dto.getStreet());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setCountry(dto.getCountry());
        address.setPinCode(dto.getPinCode());

        return address;
    }
}