package com.ecommerce.user_service.dto;

import lombok.Data;

@Data
public class APIResponse<T> {

    private String message;
    private T data;
    private boolean success;
    private int statusCode;


    public APIResponse(String message, T data, boolean success, int statusCode) {
        this.message = message;
        this.data = data;
        this.success = success;
        this.statusCode = statusCode;
    }
}