package com.ecommerce.user_service.dto;

import lombok.Data;

@Data
public class AddressDTO {

    private Long addressId;

    private String street;

    private String city;

    private String state;

    private String country;

    private String pinCode;
}
