package com.example.gicassessment.helpers;

public class ApiResponse<T> {

    private String status;   // "success" | "error"
    private String message;
    private Object errors;   // can be null, String, Map, List, etc.
    private T data;

    public ApiResponse() {}

    public ApiResponse(String status, String message, Object errors, T data) {
        this.status = status;
        this.message = message;
        this.errors = errors;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>("success", message, null, data);
    }

    public static <T> ApiResponse<T> error(String message, Object errors) {
        return new ApiResponse<>("error", message, errors, null);
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Object getErrors() { return errors; }
    public void setErrors(Object errors) { this.errors = errors; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}
