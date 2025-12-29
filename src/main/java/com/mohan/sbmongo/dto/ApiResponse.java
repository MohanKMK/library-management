package com.mohan.sbmongo.dto;


import java.time.LocalDateTime;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private LocalDateTime timestamp;
    private String path;
    private int statusCode;
    
    public ApiResponse(boolean success, String message, T data, int statusCode, String path) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.statusCode = statusCode;
        this.path = path;
        this.timestamp = LocalDateTime.now();
    }
    
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "Success", data, 200, null);
    }
    
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, message, data, 200, null);
    }
    
    public static <T> ApiResponse<T> success(T data, String message, String path) {
        return new ApiResponse<>(true, message, data, 200, path);
    }
    
    public static <T> ApiResponse<T> error(String message, int statusCode) {
        return new ApiResponse<>(false, message, null, statusCode, null);
    }
    
    public static <T> ApiResponse<T> error(String message, int statusCode, String path) {
        return new ApiResponse<>(false, message, null, statusCode, path);
    }
    
    public static <T> ApiResponse<T> error(String message, int statusCode, T data) {
        return new ApiResponse<>(false, message, data, statusCode, null);
    }
}
