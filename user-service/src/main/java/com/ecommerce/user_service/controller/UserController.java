package com.ecommerce.user_service.controller;

import com.ecommerce.user_service.dto.APIResponse;
import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import com.ecommerce.user_service.service.AddressService;
import com.ecommerce.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final AddressService addressService;

    // POST    /api/user
    @PostMapping("/")
    public ResponseEntity<APIResponse<UserResponseDTO>> createUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = userService.createUser(userRequestDTO);

        APIResponse<UserResponseDTO> response = new APIResponse<>(
                "User fetched successfully",
                userResponseDTO,
                true,
                200
        );

        return ResponseEntity.ok(response);
    }
    // GET     /api/user/all
    @GetMapping("/all")
    public ResponseEntity<APIResponse<List<UserResponseDTO>>> getAllUsers() {

        List<UserResponseDTO> users = userService.getAllUser();

        APIResponse<List<UserResponseDTO>> response = new APIResponse<>(
                "Users fetched successfully",
                users,
                true,
                200
        );

        return ResponseEntity.ok(response);
    }
    // GET     /api/user/{userId}

    @GetMapping("/{userId}")
    public ResponseEntity<APIResponse<UserResponseDTO>> getUserById(@PathVariable("userId") Long id) {
        UserResponseDTO userResponseDTO = userService.getUserById(id);

        APIResponse<UserResponseDTO> response = new APIResponse<>(
                "User fetched successfully",
                userResponseDTO,
                true,
                200
        );

        return ResponseEntity.ok(response);
    }
    // PUT     /api/user/{userId}
    @PutMapping
    public ResponseEntity<APIResponse<UserResponseDTO>> updateUser(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO userResponseDTO = userService.updateUser(userRequestDTO);
        APIResponse<UserResponseDTO> response = new APIResponse<>(
                "User fetched successfully",
                userResponseDTO,
                true,
                200
        );

        return ResponseEntity.ok(response);
    }
    // DELETE  /api/user/{userId}
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        APIResponse<String> response = new APIResponse<>(
                "User deleted successfully",
                null,
                true,
                200
        );

        return ResponseEntity.ok(response);
    }

    // GET     /api/user/email/{email}
    @GetMapping("/email")
    public ResponseEntity<APIResponse<UserResponseDTO>> fetchUserByEmail(
            @RequestParam String email) {

        UserResponseDTO user = userService.fetchUserByEmail(email);

        APIResponse<UserResponseDTO> response = new APIResponse<>(
                "User fetched successfully",
                user,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{userId}/address")
    public ResponseEntity<APIResponse<AddressDTO>> addAddress(
            @PathVariable Long userId,
            @Valid @RequestBody AddressDTO addressDTO) {

        AddressDTO savedAddress =
                addressService.addAddress(userId, addressDTO);

        APIResponse<AddressDTO> response = new APIResponse<>(
                "Address added successfully",
                savedAddress,
                true,
                HttpStatus.CREATED.value()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // GET /api/user/{userId}/address
    @GetMapping("/{userId}/address")
    public ResponseEntity<APIResponse<AddressDTO>> getAddress(
            @PathVariable Long userId) {

        AddressDTO address = addressService.getAddressByUserId(userId);

        APIResponse<AddressDTO> response = new APIResponse<>(
                "Address fetched successfully",
                address,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }

    // PUT /api/user/address/{addressId}
    @PutMapping("/address/{addressId}")
    public ResponseEntity<APIResponse<AddressDTO>> updateAddress(
            @PathVariable Long addressId,
            @Valid @RequestBody AddressDTO addressDTO) {

        AddressDTO updatedAddress =
                addressService.updateAddress(addressId, addressDTO);

        APIResponse<AddressDTO> response = new APIResponse<>(
                "Address updated successfully",
                updatedAddress,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }

    // DELETE /api/user/address/{addressId}
    @DeleteMapping("/address/{addressId}")
    public ResponseEntity<APIResponse<String>> deleteAddress(
            @PathVariable Long addressId) {

        addressService.deleteAddress(addressId);

        APIResponse<String> response = new APIResponse<>(
                "Address deleted successfully",
                null,
                true,
                HttpStatus.OK.value()
        );

        return ResponseEntity.ok(response);
    }
}