package dev.forum_api.forum_api.common;

// import lombok.*;

// @Data
public class PaginatedResponse<T> {
    public Boolean success;
    public String message;
    public DataResponse<T> data;

    public PaginatedResponse(Boolean success, String message, DataResponse<T> data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
