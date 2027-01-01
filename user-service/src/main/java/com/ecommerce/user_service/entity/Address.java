package com.ecommerce.user_service.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "address")
@Data
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    private String street;

    private String city;

    private String state;

    private String country;

    private String pinCode;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;
}
