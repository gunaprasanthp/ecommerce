package com.ecommerce.user_service.controller;

import com.ecommerce.user_service.dto.AddressDTO;
import com.ecommerce.user_service.dto.UserRequestDTO;
import com.ecommerce.user_service.dto.UserResponseDTO;
import com.ecommerce.user_service.service.AddressService;
import com.ecommerce.user_service.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import tools.jackson.databind.json.JsonMapper;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JsonMapper objectMapper;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private AddressService addressService;

    // 1. CREATE USER
    @Test
    void createUser_ShouldReturnSuccess() throws Exception {

        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setUsername("guna");
        responseDTO.setEmail("guna@gmail.com");
        responseDTO.setPhone("9876543210");

        when(userService.createUser(any(UserRequestDTO.class)))
                .thenReturn(responseDTO);

        String requestJson = """
                {
                    "username": "guna",
                    "email": "guna@gmail.com",
                    "phone": "9876543210",
                    "password": "password123",
                    "addressDTO": {
                        "street": "Anna Nagar",
                        "city": "Chennai",
                        "state": "Tamil Nadu",
                        "country": "India",
                        "pinCode": "600040"
                    }
                }
                """;

        mockMvc.perform(post("/api/user/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.username").value("guna"))
                .andExpect(jsonPath("$.data.email").value("guna@gmail.com"));

        verify(userService, times(1))
                .createUser(any(UserRequestDTO.class));
    }

    // 2. GET ALL USERS
    @Test
    void getAllUsers_ShouldReturnUserList() throws Exception {

        UserResponseDTO user1 = new UserResponseDTO();
        user1.setUsername("guna");
        user1.setEmail("guna@gmail.com");

        UserResponseDTO user2 = new UserResponseDTO();
        user2.setUsername("kamal");
        user2.setEmail("kamal@gmail.com");

        when(userService.getAllUser())
                .thenReturn(List.of(user1, user2));

        mockMvc.perform(get("/api/user/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(2))
                .andExpect(jsonPath("$.data[0].username").value("guna"))
                .andExpect(jsonPath("$.data[1].username").value("kamal"));

        verify(userService, times(1)).getAllUser();
    }

    // 3. GET USER BY ID
    @Test
    void getUserById_ShouldReturnUser() throws Exception {

        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setUsername("guna");
        responseDTO.setEmail("guna@gmail.com");

        when(userService.getUserById(1L))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.username").value("guna"))
                .andExpect(jsonPath("$.data.email").value("guna@gmail.com"));

        verify(userService, times(1)).getUserById(1L);
    }

    // 4. UPDATE USER
    @Test
    void updateUser_ShouldReturnUpdatedUser() throws Exception {

        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setUsername("guna_updated");
        responseDTO.setEmail("guna@gmail.com");

        when(userService.updateUser(any(UserRequestDTO.class)))
                .thenReturn(responseDTO);

        String requestJson = """
                {
                    "username": "guna_updated",
                    "email": "guna@gmail.com",
                    "phone": "9876543210",
                    "password": "password123",
                    "addressDTO": {
                        "street": "Anna Nagar",
                        "city": "Chennai",
                        "state": "Tamil Nadu",
                        "country": "India",
                        "pinCode": "600040"
                    }
                }
                """;

        mockMvc.perform(put("/api/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.username").value("guna_updated"));

        verify(userService, times(1))
                .updateUser(any(UserRequestDTO.class));
    }

    // 5. DELETE USER
    @Test
    void deleteUser_ShouldReturnSuccess() throws Exception {

        doNothing().when(userService).deleteUser(1L);

        mockMvc.perform(delete("/api/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message")
                        .value("User deleted successfully"));

        verify(userService, times(1)).deleteUser(1L);
    }

    // 6. FETCH USER BY EMAIL
    @Test
    void fetchUserByEmail_ShouldReturnUser() throws Exception {

        UserResponseDTO responseDTO = new UserResponseDTO();
        responseDTO.setUsername("guna");
        responseDTO.setEmail("guna@gmail.com");

        when(userService.fetchUserByEmail("guna@gmail.com"))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/user/email")
                        .param("email", "guna@gmail.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.username").value("guna"))
                .andExpect(jsonPath("$.data.email").value("guna@gmail.com"));

        verify(userService, times(1))
                .fetchUserByEmail("guna@gmail.com");
    }

    // 7. ADD ADDRESS
    @Test
    void addAddress_ShouldReturnCreatedAddress() throws Exception {

        AddressDTO responseDTO = new AddressDTO();
        responseDTO.setAddressId(1L);
        responseDTO.setStreet("Anna Nagar");
        responseDTO.setCity("Chennai");
        responseDTO.setState("Tamil Nadu");
        responseDTO.setCountry("India");
        responseDTO.setPinCode("600040");

        when(addressService.addAddress(
                eq(1L), any(AddressDTO.class)))
                .thenReturn(responseDTO);

        String requestJson = """
                {
                    "street": "Anna Nagar",
                    "city": "Chennai",
                    "state": "Tamil Nadu",
                    "country": "India",
                    "pinCode": "600040"
                }
                """;

        mockMvc.perform(post("/api/user/1/address")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.addressId").value(1))
                .andExpect(jsonPath("$.data.city").value("Chennai"));

        verify(addressService, times(1))
                .addAddress(eq(1L), any(AddressDTO.class));
    }

    // 8. GET ADDRESS BY USER ID
    @Test
    void getAddress_ShouldReturnAddress() throws Exception {

        AddressDTO responseDTO = new AddressDTO();
        responseDTO.setAddressId(1L);
        responseDTO.setStreet("Anna Nagar");
        responseDTO.setCity("Chennai");

        when(addressService.getAddressByUserId(1L))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/user/1/address"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.addressId").value(1))
                .andExpect(jsonPath("$.data.city").value("Chennai"));

        verify(addressService, times(1))
                .getAddressByUserId(1L);
    }

    // 9. UPDATE ADDRESS
    @Test
    void updateAddress_ShouldReturnUpdatedAddress() throws Exception {

        AddressDTO responseDTO = new AddressDTO();
        responseDTO.setAddressId(1L);
        responseDTO.setStreet("T Nagar");
        responseDTO.setCity("Chennai");

        when(addressService.updateAddress(
                eq(1L), any(AddressDTO.class)))
                .thenReturn(responseDTO);

        String requestJson = """
                {
                    "street": "T Nagar",
                    "city": "Chennai",
                    "state": "Tamil Nadu",
                    "country": "India",
                    "pinCode": "600017"
                }
                """;

        mockMvc.perform(put("/api/user/address/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.street").value("T Nagar"));

        verify(addressService, times(1))
                .updateAddress(eq(1L), any(AddressDTO.class));
    }

    // 10. DELETE ADDRESS
    @Test
    void deleteAddress_ShouldReturnSuccess() throws Exception {

        doNothing().when(addressService).deleteAddress(1L);

        mockMvc.perform(delete("/api/user/address/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message")
                        .value("Address deleted successfully"));

        verify(addressService, times(1))
                .deleteAddress(1L);
    }
}
