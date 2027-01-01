package com.ecommerce.user_service.service.impl;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.entity.Address;
import com.ecommerce.user_service.entity.User;
import com.ecommerce.user_service.exception.UserNotFoundException;
import com.ecommerce.user_service.mapper.AddressMapper;
import com.ecommerce.user_service.repository.AddressRepository;
import com.ecommerce.user_service.repository.UserRepository;
import com.ecommerce.user_service.service.AddressService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {


    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    // POST - Add address
    @Override
    @Transactional
    public AddressDTO addAddress(Long userId, AddressDTO addressDTO) {

    User user =
        userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User"));

        if (user.getAddress() != null) {
            throw new IllegalStateException(
                    "Address already exists for this user"
            );
        }

        Address address = addressMapper.toEntity(addressDTO);

        // Establish bidirectional relationship
        user.setAddress(address);
        address.setUser(user);

        User savedUser = userRepository.save(user);

        return addressMapper.toDTO(savedUser.getAddress());
    }

    // GET - Fetch address by user ID
    @Override
    @Transactional
    public AddressDTO getAddressByUserId(Long userId) {

    User user =
        userRepository
            .findById(userId)
            .orElseThrow(() -> new UserNotFoundException("user not found"));

        Address address = user.getAddress();

        if (address == null) {
      throw new UserNotFoundException("Address");
        }

        return addressMapper.toDTO(address);
    }

    // PUT - Update address
    @Override
    @Transactional
    public AddressDTO updateAddress(Long addressId, AddressDTO addressDTO) {

    Address address =
        addressRepository
            .findById(addressId)
            .orElseThrow(() -> new UserNotFoundException("Address"));

        address.setStreet(addressDTO.getStreet());
        address.setCity(addressDTO.getCity());
        address.setState(addressDTO.getState());
        address.setCountry(addressDTO.getCountry());
        address.setPinCode(addressDTO.getPinCode());

        Address updatedAddress = addressRepository.save(address);

        return addressMapper.toDTO(updatedAddress);
    }

    // DELETE - Delete address
    @Override
    @Transactional
    public void deleteAddress(Long addressId) {

    Address address =
        addressRepository
            .findById(addressId)
            .orElseThrow(() -> new UserNotFoundException("Address"));

        User user = address.getUser();

        if (user != null) {
            user.setAddress(null);
        }

        addressRepository.delete(address);
    }
}
