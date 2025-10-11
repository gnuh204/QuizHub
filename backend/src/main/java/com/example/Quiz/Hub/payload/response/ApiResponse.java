package com.example.Quiz.Hub.payload.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor // Thêm constructor không tham số
public class ApiResponse<T> { // Thêm <T> để sử dụng Generics
    private boolean success;
    private String message;
    private T data; // Kiểu dữ liệu sẽ được quyết định khi sử dụng

    // Constructor cho các trường hợp thành công (có data)
    public ApiResponse(boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    // Constructor cho các trường hợp chỉ cần thông báo (lỗi hoặc thành công không cần data)
    public ApiResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}